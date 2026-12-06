package cn.nukkit.network.protocol;

import cn.nukkit.math.BlockVector3;

/**
 * @author Nukkit Project Team
 */
public class RemoveBlockPacket extends DataPacket {

    public static final byte NETWORK_ID = ProtocolInfo.REMOVE_BLOCK_PACKET;

    public int x;
    public int y;
    public int z;

    @Override
    public void decode() {
        if (!ProtocolInfo.isBefore0150(this.protocol) && ProtocolInfo.isBefore0160(this.protocol)
                && this.getBuffer().length - this.getOffset() == 9) {
            // 0.15.x: x int, z int, y byte
            this.x = this.getInt();
            this.z = this.getInt();
            this.y = this.getByte();
        } else if (ProtocolInfo.isBefore0160(this.protocol)) {
            this.x = this.getInt();
            this.y = this.getInt();
            this.z = this.getInt();
        } else {
            BlockVector3 v = this.getBlockCoords();
            this.x = v.x;
            this.y = v.y;
            this.z = v.z;
        }
    }

    @Override
    public void encode() {
    }

    @Override
    public byte pid() {
        return NETWORK_ID;
    }

}
