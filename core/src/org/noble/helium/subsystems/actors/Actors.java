package org.noble.helium.subsystems.actors;

import org.noble.helium.subsystems.Subsystem;

import java.util.ArrayList;

public class Actors extends Subsystem {
  private static Actors instance;
  private final ArrayList<Actor> actors;

  private Actors() {
    actors = new ArrayList<>();
  }

  public static Actors getInstance() {
    if(instance == null) {
      instance = new Actors();
    }
    return instance;
  }

  public void addActor(Actor actor) {
    actors.add(actor);
  }

  public void clear() {
    actors.clear();
  }

  @Override
  public void update() {
    for (Actor actor : actors) {
      actor.update();
    }
    actors.removeIf(Actor::isDead);
  }

  @Override
  public void dispose() {
    clear();
  }
}
