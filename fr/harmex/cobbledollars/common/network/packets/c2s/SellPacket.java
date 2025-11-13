/*    */ package fr.harmex.cobbledollars.common.network.packets.c2s;
/*    */ 
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {2, 0, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\002\n\002\b\002\n\002\030\002\n\002\b\006\030\000 \0162\b\022\004\022\0020\0000\001:\001\016B\007¢\006\004\b\002\020\003J\027\020\007\032\0020\0062\006\020\005\032\0020\004H\026¢\006\004\b\007\020\bR\032\020\n\032\0020\t8\026X\004¢\006\f\n\004\b\n\020\013\032\004\b\f\020\r¨\006\017"}, d2 = {"Lfr/harmex/cobbledollars/common/network/packets/c2s/SellPacket;", "Lcom/cobblemon/mod/common/api/net/NetworkPacket;", "<init>", "()V", "Lnet/minecraft/class_9129;", "buffer", "", "encode", "(Lnet/minecraft/class_9129;)V", "Lnet/minecraft/class_2960;", "id", "Lnet/minecraft/class_2960;", "getId", "()Lnet/minecraft/class_2960;", "Companion", "common"})
/*    */ public final class SellPacket implements NetworkPacket<SellPacket> {
/*  7 */   public void sendToPlayer(@NotNull class_3222 player) { NetworkPacket.DefaultImpls.sendToPlayer(this, player); } public void sendToPlayers(@NotNull Iterable players) { NetworkPacket.DefaultImpls.sendToPlayers(this, players); } public void sendToAllPlayers() { NetworkPacket.DefaultImpls.sendToAllPlayers(this); } public void sendToServer() { NetworkPacket.DefaultImpls.sendToServer(this); } public void sendToPlayersAround(double x, double y, double z, double distance, @NotNull class_5321 worldKey, @NotNull Function1 exclusionCondition) { NetworkPacket.DefaultImpls.sendToPlayersAround(this, x, y, z, distance, worldKey, exclusionCondition); } @NotNull public class_8710.class_9154<SellPacket> method_56479() { return NetworkPacket.DefaultImpls.type(this); } @NotNull
/*  8 */   private final class_2960 id = ID; @NotNull public class_2960 getId() { return this.id; }
/*    */ 
/*    */   
/* 11 */   public void encode(@NotNull class_9129 buffer) { Intrinsics.checkNotNullParameter(buffer, "buffer"); } @Metadata(mv = {2, 0, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\025\020\007\032\0020\0062\006\020\005\032\0020\004¢\006\004\b\007\020\bR\027\020\n\032\0020\t8\006¢\006\f\n\004\b\n\020\013\032\004\b\f\020\r¨\006\016"}, d2 = {"Lfr/harmex/cobbledollars/common/network/packets/c2s/SellPacket$Companion;", "", "<init>", "()V", "Lnet/minecraft/class_9129;", "buf", "Lfr/harmex/cobbledollars/common/network/packets/c2s/SellPacket;", "decode", "(Lnet/minecraft/class_9129;)Lfr/harmex/cobbledollars/common/network/packets/c2s/SellPacket;", "Lnet/minecraft/class_2960;", "ID", "Lnet/minecraft/class_2960;", "getID", "()Lnet/minecraft/class_2960;", "common"})
/*    */   public static final class Companion {
/*    */     private Companion() {} @NotNull
/* 14 */     public final class_2960 getID() { return SellPacket.ID; } @NotNull
/* 15 */     public final SellPacket decode(@NotNull class_9129 buf) { Intrinsics.checkNotNullParameter(buf, "buf"); return new SellPacket(); }
/*    */   
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public static final Companion Companion = new Companion(null);
/*    */   @NotNull
/*    */   private static final class_2960 ID = MiscUtilsKt.cobbleDollarsResource("sell");
/*    */ }


/* Location:              C:\Users\carar\AppData\Roaming\ModrinthApp\profiles\COBBLEVERSE - Pokemon Adventure [Cobblemon]\mods\CobbleDollars-fabric-2.0.0+Beta-5.1+1.21.1.jar!\fr\harmex\cobbledollars\common\network\packets\c2s\SellPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */