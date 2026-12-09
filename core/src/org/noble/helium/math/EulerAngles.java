package org.noble.helium.math;

import com.badlogic.gdx.math.Vector3;

public class EulerAngles {
  private final Vector3 angles;
  public EulerAngles(float yaw, float pitch, float roll) {
    angles = new Vector3(yaw, pitch, roll);
  }

  public float getYaw() {
    return angles.x;
  }

  public float getPitch() {
    return angles.y;
  }

  public float getRoll() {
    return angles.z;
  }
}
