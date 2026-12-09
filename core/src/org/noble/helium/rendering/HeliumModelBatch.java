package org.noble.helium.rendering;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.g3d.ModelBatch;

public class HeliumModelBatch extends ModelBatch {
  private boolean working;

  public HeliumModelBatch() {
    super();
  }

  public boolean isWorking() {
    return working;
  }

  @Override
  public void begin(Camera cam) {
    super.begin(cam);
    working = true;
  }

  @Override
  public void end() {
    super.end();
    working = false;
  }
}