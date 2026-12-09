package org.noble.helium.subsystems.actors;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import org.noble.helium.Constants;
import org.noble.helium.Helium;
import org.noble.helium.HeliumIO;
import org.noble.helium.math.EulerAngles;
import org.noble.helium.handling.TextureHandler;
import org.noble.helium.math.Dimensions3;
import org.noble.helium.rendering.HeliumModelBuilder;
import org.noble.helium.subsystems.input.Action;
import org.noble.helium.subsystems.input.InputProcessing;
import org.noble.helium.subsystems.world.WorldObject;

import java.util.ArrayList;

public class PlayerController extends Actor {
  private final PerspectiveCamera camera;
  private final Helium engine;
  private static PlayerController instance;
  private EulerAngles cameraRotation;

  private PlayerController() {
    super(
        new WorldObject(
            HeliumModelBuilder.getInstance().create(HeliumModelBuilder.Shape.CUBE,
            TextureHandler.getInstance().getTexture(Color.WHITE), new Dimensions3(5f, 15f, 5f)),
            new Vector3(), WorldObject.CollisionType.STANDARD),
        100, 8f);
    engine = Helium.getInstance();

    camera = new PerspectiveCamera();
    camera.fieldOfView = 95;
    camera.viewportWidth = Gdx.graphics.getWidth();
    camera.viewportHeight = Gdx.graphics.getHeight();
    camera.position.set(10f, 10f, 10f);

    camera.near = 0.1f;
    camera.far = 5000f;
    cameraRotation = new EulerAngles(0f, 0f, 0f);
  }

  public static PlayerController getInstance() {
    if (instance == null) {
      instance = new PlayerController();
    }
    return instance;
  }

  public PerspectiveCamera getCamera() {
    return camera;
  }

  @Override
  public void setPosition(Vector3 pos) {
    super.setPosition(pos);
    camera.position.set(pos);
    worldObject.setPosition(pos);
  }

  private void rotate() {
    // Update camera rotation based on mouse movement
    float yaw = cameraRotation.getYaw() - Gdx.input.getDeltaX() * engine.getDelta() * Constants.Player.mouseSensitivity;
    float pitch = MathUtils.clamp(cameraRotation.getPitch() + Gdx.input.getDeltaY() * engine.getDelta() * Constants.Player.mouseSensitivity, -89f, 89f);
    float roll = cameraRotation.getRoll();
    cameraRotation = new EulerAngles(yaw, pitch, roll);

    Quaternion quaternion = new Quaternion().setEulerAngles(cameraRotation.getYaw(), cameraRotation.getPitch(), cameraRotation.getRoll());
    camera.direction.set(Vector3.Z).mul(quaternion);
  }

  private void setVectorFromKeyboard(Vector3 nextPos, Vector3 tmp) {
    ArrayList<Action> actions = InputProcessing.getInstance().getQueuedActions();
    final boolean ghostMode = true;
    if(!ghostMode) {
      camera.direction.set(Vector3.Z).mul(new Quaternion().setEulerAngles(cameraRotation.getYaw(), 0, 0));
    }
    for (Action a : actions) {
      if (a.getFunction() == Action.InputFunction.STRAFE_FORWARD) {
        nextPos.add(tmp.set(camera.direction).scl(getSpeed() * engine.getDelta()));
      }
      if (a.getFunction() == Action.InputFunction.STRAFE_BACKWARD) {
        nextPos.add(tmp.set(camera.direction).scl(-getSpeed() * engine.getDelta()));
      }
      if (a.getFunction() == Action.InputFunction.STRAFE_LEFT) {
        nextPos.add(tmp.set(camera.direction).crs(camera.up).nor().scl(-getSpeed() * engine.getDelta()));
      }
      if (a.getFunction() == Action.InputFunction.STRAFE_RIGHT) {
        nextPos.add(tmp.set(camera.direction).crs(camera.up).nor().scl(getSpeed() * engine.getDelta()));
      }
    }
    camera.direction.set(Vector3.Z).mul(new Quaternion().setEulerAngles(cameraRotation.getYaw(), cameraRotation.getPitch(), cameraRotation.getRoll()));
  }

  private void translate() {
    // Move the camera based on keyboard input
    Vector3 nextPos = camera.position.cpy();
    Vector3 tmp = new Vector3();

    setVectorFromKeyboard(nextPos, tmp);
    setPosition(nextPos);
  }

  public void update() {
    rotate();
    translate();
    camera.update();
    worldObject.update();

    if (getHealth() <= 0) {
      HeliumIO.notify("Player", "You Died!");
      setHealth(100);
    }
  }

  public void reset() {
    setPosition(new Vector3(0f, 0f, 0f));
  }

  @Override
  public void dispose() {
  }
}
