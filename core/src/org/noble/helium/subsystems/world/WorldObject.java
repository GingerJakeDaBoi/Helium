package org.noble.helium.subsystems.world;

import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import org.noble.helium.math.Box3D;
import org.noble.helium.math.Dimensions3;
import org.noble.helium.HeliumIO;
import us.ihmc.euclid.tuple3D.interfaces.Point3DBasics;

public class WorldObject extends ModelInstance {
  private final Box3D box;
  private boolean shouldRender;
  private final int collisionType;

  public WorldObject(Model model, Vector3 position, int collision) {
    super(model);

    BoundingBox boundingBox = new BoundingBox();
    Vector3 dimensions = new Vector3();
    model.calculateBoundingBox(boundingBox);
    boundingBox.getDimensions(dimensions);
    box = new Box3D(position, new Dimensions3(dimensions.x, dimensions.y, dimensions.z));

    setPosition(position);
    collisionType = collision;
    shouldRender = true;
    World.getInstance().add(this);
  }

  public int getCollisionType() {
    return collisionType;
  }

  public void setPosition(Vector3 position) {
    box.setPosition(position);
    transform.setToTranslation(position);
  }

  public Dimensions3 getDimensions() {
    return new Dimensions3((float) box.getSizeX(), (float) box.getSizeY(), (float) box.getSizeZ());
  }

  public Box3D getBox() {
    return box;
  }

  public void setShouldRender(boolean shouldRender) {
    this.shouldRender = shouldRender;
  }

  public boolean shouldRender() {
    return shouldRender;
  }

  public Vector3 getPosition() {
    Point3DBasics position = box.getPosition();
    return new Vector3((float) position.getX(), (float) position.getY(), (float) position.getZ());
  }

  public boolean isColliding(WorldObject object) {
    if(object == null) {
      HeliumIO.println("Physics", "WorldObject is null", HeliumIO.printType.ERROR);
      return false;
    }

    if(collisionType == CollisionType.NONE || object.getCollisionType() == CollisionType.NONE) {
      return false;
    }

    return box.intersects(object.getBox());
  }

  public void update() {
    box.set(new Box3D(getPosition(), getDimensions()));
  }

  public void dispose() {
    this.model.dispose();
  }

  public interface CollisionType {
    int CLIMBABLE = 0;
    int STANDARD = 1;
    int NONE = 2;
  }
}
