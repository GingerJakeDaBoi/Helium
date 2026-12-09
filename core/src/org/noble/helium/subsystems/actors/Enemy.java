package org.noble.helium.subsystems.actors;

import com.badlogic.gdx.math.Vector3;
import org.noble.helium.Helium;
import org.noble.helium.subsystems.Audio;
import org.noble.helium.subsystems.world.WorldObject;

public class Enemy extends Actor {
  private final Actor followingActor;
  private final int strength;
  private float timer;

  public Enemy(WorldObject object, int startingHealth, int strength, float speed, Actor followingActor) {
    super(object, startingHealth, speed);
    this.strength = strength;
    this.followingActor = followingActor;
    timer = 0.0f;
  }

  @Override
  public void update() {
    worldObject.update();
    Vector3 nextPosition = new Vector3(getPosition().x, getPosition().y, getPosition().z);
    float delta = Helium.getInstance().getDelta();
    WorldObject target = followingActor.getWorldObject();
    if (target == null) {
      return;
    }

    if (!worldObject.getBox().intersects(target.getBox())) {
      if (target.getPosition().x > getX()) {
        nextPosition.x += getSpeed() * delta;
      } else if (target.getPosition().x < getX()) {
        nextPosition.x -= getSpeed() * delta;
      }

      if (target.getPosition().y - target.getDimensions().getDepth() > getY() - this.getWorldObject().getDimensions().getDepth()) {
        nextPosition.y += getSpeed() * delta;
      } else if (target.getPosition().y - target.getDimensions().getDepth() < getY() - this.getWorldObject().getDimensions().getDepth()) {
        nextPosition.y -= getSpeed() * delta;
      }

      if (target.getPosition().z > getZ()) {
        nextPosition.z += getSpeed() * delta;
      } else if (target.getPosition().z < getZ()) {
        nextPosition.z -= getSpeed() * delta;
      }
      timer = 1.0f;
    } else {
      timer += delta;
      if(timer >= 1.0f) {
        followingActor.setHealth(followingActor.getHealth() - strength);
        Audio.getInstance().playSound("hurt.wav");
        timer = 0.0f;
      }
    }

    if (getHealth() <= 0) {
      die();
    }

    setPosition(nextPosition);
  }

  @Override
  public void dispose() {
  }

  @Override
  public void setPosition(Vector3 position) {
    super.setPosition(position);
    worldObject.setPosition(position);
  }
}
