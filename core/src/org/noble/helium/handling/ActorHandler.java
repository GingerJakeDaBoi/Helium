package org.noble.helium.handling;

import org.noble.helium.actors.Actor;

import java.util.ArrayList;

public class ActorHandler {
  //TODO: Should be a subsystem
  private static ActorHandler instance;
  private final ArrayList<Actor> actors;

  private ActorHandler() {
    actors = new ArrayList<>();
  }

  public static ActorHandler getInstance() {
    if(instance == null) {
      instance = new ActorHandler();
    }
    return instance;
  }

  public void update() {
    for (Actor actor : actors) {
      actor.update();
    }
    actors.removeIf(Actor::isDead);
  }

  public void addActor(Actor actor) {
    actors.add(actor);
  }

  public void clear() {
    actors.clear();
  }
}
