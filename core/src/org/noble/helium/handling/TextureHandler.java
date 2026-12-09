package org.noble.helium.handling;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import org.noble.helium.HeliumIO;

import java.util.HashMap;
import java.util.Map;

public class TextureHandler {
  private static TextureHandler instance;
  private final HashMap<String, Texture> textures;

  private TextureHandler() {
    textures = new HashMap<>();
    HeliumIO.println("Texture Handler","Texture handler initialized");
  }

  public static TextureHandler getInstance() {
    if (instance == null) {
      instance = new TextureHandler();
    }
    return instance;
  }

  private void loadTexture(String textureName) {
    if (textures.get(textureName) == null) {
      HeliumIO.println("Texture Handler","Loading texture: " + textureName);
      textures.put(textureName, new Texture(Gdx.files.internal(textureName)));
    }
  }

  private void loadTexture(Color color) {
    if(textures.get(color.toString()) == null) {
      HeliumIO.println("Texture Handler","Loading texture: " + color);
      Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
      pixmap.setColor(color);
      pixmap.fill();
      Texture texture = new Texture(pixmap);
      pixmap.dispose();
      textures.put(color.toString(), texture);
    }
  }

  public Texture getTexture(String textureName) {
    loadTexture(textureName);
    return textures.get(textureName);
  }

  public Texture getTexture(Color color) {
    loadTexture(color);
    return textures.get(color.toString());
  }

  public void clear() {
    for (Map.Entry<String, Texture> entry : textures.entrySet()) {
      entry.getValue().dispose();
    }
    textures.clear();
  }
}
