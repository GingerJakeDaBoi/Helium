package org.noble.helium.subsystems.actors;

import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Disposable;
import org.noble.helium.subsystems.world.WorldObject;

public abstract class Actor implements Disposable {
  private int health;
  private float speed;
  private boolean isDead;
  public WorldObject worldObject;

  public Actor(WorldObject object, int startingHealth, float speed) {
    health = startingHealth;
    this.speed = speed;
    isDead = false;
    worldObject = object;
    Actors.getInstance().addActor(this);
  }

  public boolean isDead() {
    return isDead;
  }

  public int getHealth() {
    return health;
  }

  public float getSpeed() {
    return speed;
  }

  public float getX() {
    return worldObject.getPosition().x;
  }

  public float getY() {
    return worldObject.getPosition().y;
  }

  public float getZ() {
    return worldObject.getPosition().z;
  }

  public Vector3 getPosition() {
    return worldObject.getPosition();
  }

  public WorldObject getWorldObject() {
    return worldObject;
  }

  public void die() {
    isDead = true;
    worldObject.setShouldRender(false);
  }

  public void setSpeed(float speed) {
    this.speed = speed;
  }

  public void setPosition(Vector3 newPosition) {
    worldObject.setPosition(newPosition);
  }

  public void setHealth(int health) {
    this.health = health;
  }

  public abstract void update();
}
