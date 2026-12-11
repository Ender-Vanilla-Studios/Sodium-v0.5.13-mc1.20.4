package me.jellysquid.mods.sodium.client.gl.arena;

class PendingBufferCopyCommand {
    public final int readOffset; /* Uint32 */
    public final int writeOffset; /* Uint32 */

    public int length;

    PendingBufferCopyCommand(int readOffset, int writeOffset, int length) {
        this.readOffset = readOffset;
        this.writeOffset = writeOffset;
        this.length = length;
    }
}
