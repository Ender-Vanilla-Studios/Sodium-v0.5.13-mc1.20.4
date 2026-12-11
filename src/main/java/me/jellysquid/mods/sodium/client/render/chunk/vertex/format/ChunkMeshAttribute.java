package me.jellysquid.mods.sodium.client.render.chunk.vertex.format;

public enum ChunkMeshAttribute {
    POSITION,
    COLOR,
    TEXTURE,
    LIGHT_MATERIAL_INDEX;

    /**
     * Compatibility aliases for the Sodium 0.5.8 (Minecraft 1.20.4) API.
     *
     * <p>0.5.8 used a different set of vertex attribute names for the same underlying data. These aliases let
     * mods compiled against 0.5.8 resolve and use the attributes of the current vertex format.</p>
     */
    public static final ChunkMeshAttribute POSITION_MATERIAL_MESH = POSITION;
    public static final ChunkMeshAttribute COLOR_SHADE = COLOR;
    public static final ChunkMeshAttribute BLOCK_TEXTURE = TEXTURE;
    public static final ChunkMeshAttribute LIGHT_TEXTURE = LIGHT_MATERIAL_INDEX;
}
