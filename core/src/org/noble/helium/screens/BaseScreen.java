package org.noble.helium.screens;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import org.noble.helium.Helium;
import org.noble.helium.actors.PlayerController;
import org.noble.helium.handling.ActorHandler;
import org.noble.helium.subsystems.world.World;
import org.noble.helium.handling.TextureHandler;
import org.noble.helium.rendering.HeliumModelBatch;
import org.noble.helium.rendering.HeliumModelBuilder;
import org.noble.helium.subsystems.ui.UserInterface;

public class BaseScreen implements Screen {
  public final Helium game;
  public final HeliumModelBatch batch;
  public final PlayerController player;
  public final TextureHandler textureHandler;
  public final HeliumModelBuilder modelBuilder;
  public final World world;
  public final ActorHandler actorHandler;
  private final Viewport viewport;

  public BaseScreen() {
    game = Helium.getInstance();
    batch = game.getModelBatch();
    player = PlayerController.getInstance();
    modelBuilder = HeliumModelBuilder.getInstance();
    world = World.getInstance();
    actorHandler = ActorHandler.getInstance();
    textureHandler = TextureHandler.getInstance();
    game.setState(Helium.State.PLAY);
    viewport = new ScreenViewport(player.getCamera());
  }

  @Override
  public void show() {

  }

  @Override
  public void render(float delta) {
    if(game.getState() == Helium.State.PLAY) {
      player.update();
      actorHandler.update();
    }
  }

  @Override
  public void resize(int x, int y) {
    if(player.getWorldObject() == null) {
      return;
    }
    Vector3 playerPos = player.getPosition();
    viewport.update(x, y, true);
    player.setPosition(playerPos);
    UserInterface.getInstance().reset();
  }

  @Override
  public void pause() {
    game.setState(Helium.State.PAUSE);
  }

  @Override
  public void resume() {
    game.setState(Helium.State.PLAY);
  }

  @Override
  public void hide() {

  }

  @Override
  public void dispose() {
    world.clear();
    actorHandler.clear();
  }
}
