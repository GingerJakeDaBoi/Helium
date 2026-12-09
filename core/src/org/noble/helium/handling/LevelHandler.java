package org.noble.helium.handling;

import org.noble.helium.Helium;
import org.noble.helium.screens.HeliumLevel;
import org.noble.helium.screens.tests.PhysicsTest;
import org.noble.helium.HeliumIO;
import org.noble.helium.subsystems.world.World;

public class LevelHandler {
  private static LevelHandler instance;
  private HeliumLevel currentLevel;
  private final Helium helium;
  private final World world;

  private LevelHandler() {
    helium = Helium.getInstance();
    world = World.getInstance();
    changeScreen(new PhysicsTest());
    HeliumIO.println("Level Handler","Level handler initialized");
  }

  public static LevelHandler getInstance() {
    if (instance == null) {
      instance = new LevelHandler();
    }
    return instance;
  }

  public String getLevelName() {
    return currentLevel.getSimpleName();
  }

  public void dispose() {
    currentLevel.dispose();
  }

  public void changeScreen(HeliumLevel level) {
    if (currentLevel != null) {
      HeliumIO.println("Level Handler", "Changing screen to " + level.getSimpleName());
    } else {
      HeliumIO.println("Level Handler","Starting game on " + level.getSimpleName());
    }
    TextureHandler.getInstance().clear();
    world.clear();
    helium.setScreen(level);
    if (currentLevel != null) {
      currentLevel.dispose();
    }
    currentLevel = level;
  }
}