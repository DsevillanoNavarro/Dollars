/*    */ package fr.harmex.cobbledollars.common.network.packets.c2s;
/*    */ 
/*    */ import com.cobblemon.mod.common.api.net.NetworkPacket;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {2, 0, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\002\n\002\b\005\n\002\030\002\n\002\b\006\030\000 \0232\b\022\004\022\0020\0000\001:\001\023B\017\022\006\020\003\032\0020\002¢\006\004\b\004\020\005J\027\020\t\032\0020\b2\006\020\007\032\0020\006H\026¢\006\004\b\t\020\nR\027\020\003\032\0020\0028\006¢\006\f\n\004\b\003\020\013\032\004\b\f\020\rR\032\020\017\032\0020\0168\026X\004¢\006\f\n\004\b\017\020\020\032\004\b\021\020\022¨\006\024"}, d2 = {"Lfr/harmex/cobbledollars/common/network/packets/c2s/CloseShopPacket;", "Lcom/cobblemon/mod/common/api/net/NetworkPacket;", "Ljava/util/UUID;", "merchantUUID", "<init>", "(Ljava/util/UUID;)V", "Lnet/minecraft/class_9129;", "buffer", "", "encode", "(Lnet/minecraft/class_9129;)V", "Ljava/util/UUID;", "getMerchantUUID", "()Ljava/util/UUID;", "Lnet/minecraft/class_2960;", "id", "Lnet/minecraft/class_2960;", "getId", "()Lnet/minecraft/class_2960;", "Companion", "common"})
/*    */ public final class CloseShopPacket implements NetworkPacket<CloseShopPacket> {
/*  8 */   public CloseShopPacket(@NotNull UUID merchantUUID) { this.merchantUUID = merchantUUID;
/*  9 */     this.id = ID; } @NotNull public final UUID getMerchantUUID() { return this.merchantUUID; } public void sendToPlayer(@NotNull class_3222 player) { NetworkPacket.DefaultImpls.sendToPlayer(this, player); } public void sendToPlayers(@NotNull Iterable players) { NetworkPacket.DefaultImpls.sendToPlayers(this, players); } @NotNull public class_2960 getId() { return this.id; }
/*    */   public void sendToAllPlayers() { NetworkPacket.DefaultImpls.sendToAllPlayers(this); }
/*    */   public void sendToServer() { NetworkPacket.DefaultImpls.sendToServer(this); }
/* 12 */   public void sendToPlayersAround(double x, double y, double z, double distance, @NotNull class_5321 worldKey, @NotNull Function1 exclusionCondition) { NetworkPacket.DefaultImpls.sendToPlayersAround(this, x, y, z, distance, worldKey, exclusionCondition); } @NotNull public class_8710.class_9154<CloseShopPacket> method_56479() { return NetworkPacket.DefaultImpls.type(this); } public void encode(@NotNull class_9129 buffer) { Intrinsics.checkNotNullParameter(buffer, "buffer"); buffer.method_10797(this.merchantUUID); }
/*    */    @Metadata(mv = {2, 0, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\025\020\007\032\0020\0062\006\020\005\032\0020\004¢\006\004\b\007\020\bR\027\020\n\032\0020\t8\006¢\006\f\n\004\b\n\020\013\032\004\b\f\020\r¨\006\016"}, d2 = {"Lfr/harmex/cobbledollars/common/network/packets/c2s/CloseShopPacket$Companion;", "", "<init>", "()V", "Lnet/minecraft/class_9129;", "buffer", "Lfr/harmex/cobbledollars/common/network/packets/c2s/CloseShopPacket;", "decode", "(Lnet/minecraft/class_9129;)Lfr/harmex/cobbledollars/common/network/packets/c2s/CloseShopPacket;", "Lnet/minecraft/class_2960;", "ID", "Lnet/minecraft/class_2960;", "getID", "()Lnet/minecraft/class_2960;", "common"})
/*    */   public static final class Companion { private Companion() {}
/*    */     @NotNull
/* 16 */     public final class_2960 getID() { return CloseShopPacket.ID; } @NotNull
/* 17 */     public final CloseShopPacket decode(@NotNull class_9129 buffer) { Intrinsics.checkNotNullParameter(buffer, "buffer"); Intrinsics.checkNotNullExpressionValue(buffer.method_10790(), "readUUID(...)"); return new CloseShopPacket(buffer.method_10790()); }
/*    */      }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   public static final Companion Companion = new Companion(null);
/*    */   @NotNull
/*    */   private final UUID merchantUUID;
/*    */   @NotNull
/*    */   private final class_2960 id;
/*    */   @NotNull
/*    */   private static final class_2960 ID = MiscUtilsKt.cobbleDollarsResource("close_shop");
/*    */ }


/* Location:              C:\Users\carar\AppData\Roaming\ModrinthApp\profiles\COBBLEVERSE - Pokemon Adventure [Cobblemon]\mods\CobbleDollars-fabric-2.0.0+Beta-5.1+1.21.1.jar!\fr\harmex\cobbledollars\common\network\packets\c2s\CloseShopPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */