package me.jellysquid.mods.sodium.client.render.chunk.shader;

public class ChunkShaderBindingPoints {
    public static final int ATTRIBUTE_POSITION = 0;
    public static final int ATTRIBUTE_COLOR = 1;
    public static final int ATTRIBUTE_TEXTURE = 2;
    public static final int ATTRIBUTE_LIGHT_MATERIAL_INDEX = 3;

    public static final int FRAG_COLOR = 0;

    /**
     * Compatibility aliases for the Sodium 0.5.8 (Minecraft 1.20.4) API. They point at the attribute which
     * carries the same data in the current vertex format.
     */
    public static final int ATTRIBUTE_POSITION_ID = ATTRIBUTE_POSITION;
    public static final int ATTRIBUTE_BLOCK_TEXTURE = ATTRIBUTE_TEXTURE;
    public static final int ATTRIBUTE_LIGHT_TEXTURE = ATTRIBUTE_LIGHT_MATERIAL_INDEX;
}
