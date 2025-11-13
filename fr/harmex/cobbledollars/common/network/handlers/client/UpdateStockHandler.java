/*    */ package fr.harmex.cobbledollars.common.network.handlers.client;
/*    */ import fr.harmex.cobbledollars.common.network.packets.s2c.UpdateStockPacket;
/*    */ import kotlin.collections.CollectionsKt;
/*    */ import net.minecraft.class_310;
/*    */ 
/*    */ @Metadata(mv = {2, 0, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\002\n\002\b\003\bÆ\002\030\0002\b\022\004\022\0020\0020\001B\t\b\002¢\006\004\b\003\020\004J\037\020\t\032\0020\b2\006\020\005\032\0020\0022\006\020\007\032\0020\006H\026¢\006\004\b\t\020\n¨\006\013"}, d2 = {"Lfr/harmex/cobbledollars/common/network/handlers/client/UpdateStockHandler;", "Lcom/cobblemon/mod/common/api/net/ClientNetworkPacketHandler;", "Lfr/harmex/cobbledollars/common/network/packets/s2c/UpdateStockPacket;", "<init>", "()V", "packet", "Lnet/minecraft/class_310;", "client", "", "handle", "(Lfr/harmex/cobbledollars/common/network/packets/s2c/UpdateStockPacket;Lnet/minecraft/class_310;)V", "common"})
/*    */ @SourceDebugExtension({"SMAP\nUpdateStockHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateStockHandler.kt\nfr/harmex/cobbledollars/common/network/handlers/client/UpdateStockHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
/*    */ public final class UpdateStockHandler implements ClientNetworkPacketHandler<UpdateStockPacket> {
/*    */   public void handle(@NotNull UpdateStockPacket packet, @NotNull class_310 client) {
/* 10 */     Intrinsics.checkNotNullParameter(packet, "packet"); Intrinsics.checkNotNullParameter(client, "client"); class_1703 class_1703 = (client.field_1724 != null) ? client.field_1724.field_7512 : null; Object object = (class_1703 instanceof fr.harmex.cobbledollars.common.world.inventory.ShopMenu) ? class_1703 : null; int $i$a$-let-UpdateStockHandler$handle$1 = 0;
/*    */     
/* 12 */     if (Intrinsics.areEqual(object.getCobbleMerchant().getMerchantUUID(), packet.getMerchantUUID()))
/*    */     {
/* 14 */       if ((Category)CollectionsKt.getOrNull((List)object.getShop(), packet.getCategoryIndex()) != null && ((Category)CollectionsKt.getOrNull((List)object.getShop(), packet.getCategoryIndex())).getOffers() != null && (Offer)CollectionsKt.getOrNull(((Category)CollectionsKt.getOrNull((List)object.getShop(), packet.getCategoryIndex())).getOffers(), packet.getOfferIndex()) != null) { Offer it = (Offer)CollectionsKt.getOrNull(((Category)CollectionsKt.getOrNull((List)object.getShop(), packet.getCategoryIndex())).getOffers(), packet.getOfferIndex());
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 19 */         int $i$a$-let-UpdateStockHandler$handle$1$1 = 0;
/*    */         it.setStock(packet.getNewStock()); }
/*    */       else
/*    */       { (Offer)CollectionsKt.getOrNull(((Category)CollectionsKt.getOrNull((List)object.getShop(), packet.getCategoryIndex())).getOffers(), packet.getOfferIndex()); }
/*    */        } 
/*    */     (class_1703 instanceof fr.harmex.cobbledollars.common.world.inventory.ShopMenu) ? class_1703 : null;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public static final UpdateStockHandler INSTANCE = new UpdateStockHandler();
/*    */ }


/* Location:              C:\Users\carar\AppData\Roaming\ModrinthApp\profiles\COBBLEVERSE - Pokemon Adventure [Cobblemon]\mods\CobbleDollars-fabric-2.0.0+Beta-5.1+1.21.1.jar!\fr\harmex\cobbledollars\common\network\handlers\client\UpdateStockHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */