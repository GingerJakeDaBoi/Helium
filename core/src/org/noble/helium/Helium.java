package org.noble.helium;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL32;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.utils.ScreenUtils;
import org.noble.helium.handling.LevelHandler;
import org.noble.helium.subsystems.Audio;
import org.noble.helium.subsystems.actors.Actors;
import org.noble.helium.subsystems.world.World;
import org.noble.helium.handling.TextureHandler;
import org.noble.helium.subsystems.ui.UserInterface;
import org.noble.helium.subsystems.input.InputProcessing;
import org.noble.helium.rendering.HeliumModelBatch;
import org.noble.helium.subsystems.Subsystem;

import java.util.ArrayList;
import java.util.Objects;

public class Helium extends Game {
  private State state;
  private WindowMode windowMode;
  private float delta;
  private String windowTitle;
  private Color backgroundColor;
  private static Helium instance;
  private final ArrayList<Subsystem> subsystems;
  private HeliumModelBatch modelBatch;
  private LevelHandler levelHandler;
  private Environment environment;

  private Helium() {
    subsystems = new ArrayList<>();
  }

  public static Helium getInstance() {
    if(instance == null) {
      instance = new Helium();
    }
    return instance;
  }

  public HeliumModelBatch getModelBatch() {
    if(modelBatch == null) {
      modelBatch = new HeliumModelBatch();
    }
    return modelBatch;
  }

  public Environment getEnvironment() {
    if(environment == null) {
      //TODO: Depending on context, return a different type of environment?
      environment = new Environment();
      environment.set(new ColorAttribute(ColorAttribute.AmbientLight, 0.4f, 0.4f, 0.4f, 1.0f));
      environment.add(new DirectionalLight().set(0.8f,0.8f,0.8f,-1f,-0.8f,-0.2f));
    }
    return environment;
  }

  public WindowMode getWindowMode() {
    return windowMode;
  }

  public State getState() {
    return state;
  }

  public float getDelta() {
    return delta;
  }

  public float getFPS() {
    return Gdx.graphics.getFramesPerSecond();
  }

  public Color getBackgroundColor() {
    return backgroundColor;
  }

  @Override
  public void create() {
    HeliumIO.println("Telemetry", "Warnings look like this", HeliumIO.printType.WARNING);
    HeliumIO.println("Telemetry", "Errors look like this", HeliumIO.printType.ERROR);
    setBackgroundColor(Color.BLACK);
    setWindowMode(WindowMode.WINDOWED);

    SystemInformation.getInstance();
    levelHandler = LevelHandler.getInstance();
    subsystems.add(Audio.getInstance());
    subsystems.add(World.getInstance());
    subsystems.add(InputProcessing.getInstance());
    subsystems.add(UserInterface.getInstance());
    subsystems.add(Actors.getInstance());

    modelBatch = new HeliumModelBatch();
    HeliumIO.println(Constants.Engine.prettyName, "Ready to render!");
  }

  @Override
  public void render() {
    //FIXME: If the game is in windowed mode, the FPS is not entirely stable.
    // I thought the problem was the physics--I was wrong.
    delta = Gdx.graphics.getDeltaTime();
    setTitle(Constants.Engine.prettyName + " - " + levelHandler.getLevelName() + " - " + getState());

    if(getModelBatch().isWorking()) {
      getModelBatch().end();
      HeliumIO.println("Renderer", "Model batch was not ended last cycle", HeliumIO.printType.ERROR);
    }

    Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    Gdx.gl.glClear(GL32.GL_COLOR_BUFFER_BIT | GL32.GL_DEPTH_BUFFER_BIT);
    ScreenUtils.clear(getBackgroundColor());

    super.render();
    subsystems.forEach(Subsystem::update);
  }

  public void setWindowMode(WindowMode windowMode) {
    switch(windowMode) {
      case WINDOWED -> Gdx.graphics.setWindowedMode(1280, 720);
      case FULLSCREEN -> Gdx.graphics.setFullscreenMode(Gdx.graphics.getDisplayMode());
      case MAXIMIZED -> Gdx.graphics.setWindowedMode(Gdx.graphics.getDisplayMode().width, Gdx.graphics.getDisplayMode().height);
    }

    this.windowMode = windowMode;
  }

  public void setState(State state) {
    if(state == this.state) {
      return;
    }

    this.state = state;

    switch(this.state) {
      case PLAY -> Gdx.input.setCursorCatched(true);
      case PAUSE -> Gdx.input.setCursorCatched(false);
    }

    HeliumIO.println("Helium", "Game state set to " + state);
  }

  public void setBackgroundColor(Color color) {
    backgroundColor = color;
  }

  public void setTitle(String title) {
    if(!Objects.equals(title, windowTitle)) {
      windowTitle = title;
      Gdx.graphics.setTitle(windowTitle);
    }
  }

  public enum State {
    PLAY, PAUSE
  }

  public enum WindowMode {
    WINDOWED, BORDERLESS, FULLSCREEN, MAXIMIZED
  }

  @Override
  public void dispose() {
    TextureHandler.getInstance().clear();
    World.getInstance().clear();
    subsystems.forEach(Subsystem::dispose);
    levelHandler.dispose();
  }
}
