/*    */ package fr.harmex.cobbledollars.common.utils.extensions;
/*    */ 
/*    */ import fr.harmex.cobbledollars.common.world.item.trading.shop.Category;
/*    */ import fr.harmex.cobbledollars.common.world.item.trading.shop.Offer;
/*    */ import kotlin.jvm.functions.Function2;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import net.minecraft.class_2540;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {2, 0, 0}, k = 2, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\002\n\002\b\002\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\006\032\021\020\002\032\0020\001*\0020\000¢\006\004\b\002\020\003\032\031\020\006\032\0020\005*\0020\0002\006\020\004\032\0020\001¢\006\004\b\006\020\007\032\021\020\t\032\0020\b*\0020\000¢\006\004\b\t\020\n\032\031\020\f\032\0020\005*\0020\0002\006\020\013\032\0020\b¢\006\004\b\f\020\r\032\021\020\017\032\0020\016*\0020\000¢\006\004\b\017\020\020\032\031\020\022\032\0020\005*\0020\0002\006\020\021\032\0020\016¢\006\004\b\022\020\023\032\021\020\025\032\0020\024*\0020\000¢\006\004\b\025\020\026\032\031\020\030\032\0020\000*\0020\0002\006\020\027\032\0020\024¢\006\004\b\030\020\031\032\021\020\033\032\0020\032*\0020\000¢\006\004\b\033\020\034\032\031\020\036\032\0020\005*\0020\0002\006\020\035\032\0020\032¢\006\004\b\036\020\037¨\006 "}, d2 = {"Lnet/minecraft/class_2540;", "Lfr/harmex/cobbledollars/common/world/item/trading/shop/Shop;", "readShop", "(Lnet/minecraft/class_2540;)Lfr/harmex/cobbledollars/common/world/item/trading/shop/Shop;", "shop", "", "writeShop", "(Lnet/minecraft/class_2540;Lfr/harmex/cobbledollars/common/world/item/trading/shop/Shop;)V", "Lfr/harmex/cobbledollars/common/world/item/trading/shop/Bank;", "readBank", "(Lnet/minecraft/class_2540;)Lfr/harmex/cobbledollars/common/world/item/trading/shop/Bank;", "bank", "writeBank", "(Lnet/minecraft/class_2540;Lfr/harmex/cobbledollars/common/world/item/trading/shop/Bank;)V", "Lfr/harmex/cobbledollars/common/world/item/trading/shop/Category;", "readCategory", "(Lnet/minecraft/class_2540;)Lfr/harmex/cobbledollars/common/world/item/trading/shop/Category;", "category", "writeCategory", "(Lnet/minecraft/class_2540;Lfr/harmex/cobbledollars/common/world/item/trading/shop/Category;)V", "Ljava/math/BigInteger;", "readBigInt", "(Lnet/minecraft/class_2540;)Ljava/math/BigInteger;", "bigInt", "writeBigInt", "(Lnet/minecraft/class_2540;Ljava/math/BigInteger;)Lnet/minecraft/class_2540;", "Lfr/harmex/cobbledollars/common/world/item/trading/shop/Offer;", "readOffer", "(Lnet/minecraft/class_2540;)Lfr/harmex/cobbledollars/common/world/item/trading/shop/Offer;", "offer", "writeOffer", "(Lnet/minecraft/class_2540;Lfr/harmex/cobbledollars/common/world/item/trading/shop/Offer;)V", "common"})
/*    */ public final class FriendlyByteBufExtensionKt {
/*    */   @NotNull
/* 13 */   public static final Shop readShop(@NotNull class_2540 $this$readShop) { Intrinsics.checkNotNullParameter($this$readShop, "<this>"); Intrinsics.checkNotNullExpressionValue($this$readShop.method_34068(ArrayList::new, FriendlyByteBufExtensionKt::readShop$lambda$0::readShop$lambda$1), "readCollection(...)"); return new Shop((ArrayList)$this$readShop.method_34068(ArrayList::new, FriendlyByteBufExtensionKt::readShop$lambda$0::readShop$lambda$1)); } private static final Category readShop$lambda$0(class_2540 buf) { Intrinsics.checkNotNull(buf); return readCategory(buf); } private static final Category readShop$lambda$1(Function1 $tmp0, Object object) { Intrinsics.checkNotNullParameter($tmp0, "$tmp0"); return (Category)$tmp0.invoke(object); }
/*    */   
/* 15 */   public static final void writeShop(@NotNull class_2540 $this$writeShop, @NotNull Shop shop) { Intrinsics.checkNotNullParameter($this$writeShop, "<this>"); Intrinsics.checkNotNullParameter(shop, "shop"); $this$writeShop.method_34062((Collection)shop, FriendlyByteBufExtensionKt::writeShop$lambda$2::writeShop$lambda$3); } private static final void writeShop$lambda$3(Function2 $tmp0, Object object, Category object2) { Intrinsics.checkNotNullParameter($tmp0, "$tmp0"); $tmp0.invoke(object, object2); } private static final Unit writeShop$lambda$2(class_2540 buf, Category category) {
/* 16 */     Intrinsics.checkNotNull(buf); Intrinsics.checkNotNull(category); writeCategory(buf, category);
/* 17 */     return Unit.INSTANCE;
/*    */   }
/*    */   @NotNull
/* 20 */   public static final Bank readBank(@NotNull class_2540 $this$readBank) { Intrinsics.checkNotNullParameter($this$readBank, "<this>"); Intrinsics.checkNotNullExpressionValue($this$readBank.method_34068(ArrayList::new, FriendlyByteBufExtensionKt::readBank$lambda$4::readBank$lambda$5), "readCollection(...)"); return new Bank((ArrayList)$this$readBank.method_34068(ArrayList::new, FriendlyByteBufExtensionKt::readBank$lambda$4::readBank$lambda$5)); } private static final Offer readBank$lambda$4(class_2540 buf) { Intrinsics.checkNotNull(buf); return readOffer(buf); } private static final Offer readBank$lambda$5(Function1 $tmp0, Object object) { Intrinsics.checkNotNullParameter($tmp0, "$tmp0"); return (Offer)$tmp0.invoke(object); }
/*    */   
/* 22 */   public static final void writeBank(@NotNull class_2540 $this$writeBank, @NotNull Bank bank) { Intrinsics.checkNotNullParameter($this$writeBank, "<this>"); Intrinsics.checkNotNullParameter(bank, "bank"); $this$writeBank.method_34062((Collection)bank, FriendlyByteBufExtensionKt::writeBank$lambda$6::writeBank$lambda$7); } private static final void writeBank$lambda$7(Function2 $tmp0, Object object, Offer object2) { Intrinsics.checkNotNullParameter($tmp0, "$tmp0"); $tmp0.invoke(object, object2); } private static final Unit writeBank$lambda$6(class_2540 buf, Offer offer) {
/* 23 */     Intrinsics.checkNotNull(buf); Intrinsics.checkNotNull(offer); writeOffer(buf, offer);
/* 24 */     return Unit.INSTANCE;
/*    */   }
/*    */   @NotNull
/* 27 */   public static final Category readCategory(@NotNull class_2540 $this$readCategory) { Intrinsics.checkNotNullParameter($this$readCategory, "<this>"); Intrinsics.checkNotNullExpressionValue($this$readCategory.method_19772(), "readUtf(...)"); Intrinsics.checkNotNullExpressionValue($this$readCategory.method_34068(ArrayList::new, FriendlyByteBufExtensionKt::readCategory$lambda$8::readCategory$lambda$9), "readCollection(...)"); return new Category($this$readCategory.method_19772(), (ArrayList)$this$readCategory.method_34068(ArrayList::new, FriendlyByteBufExtensionKt::readCategory$lambda$8::readCategory$lambda$9)); } private static final Offer readCategory$lambda$8(class_2540 buf) { Intrinsics.checkNotNull(buf); return readOffer(buf); } private static final Offer readCategory$lambda$9(Function1 $tmp0, Object object) { Intrinsics.checkNotNullParameter($tmp0, "$tmp0"); return (Offer)$tmp0.invoke(object); }
/*    */   
/* 29 */   public static final void writeCategory(@NotNull class_2540 $this$writeCategory, @NotNull Category category) { Intrinsics.checkNotNullParameter($this$writeCategory, "<this>"); Intrinsics.checkNotNullParameter(category, "category"); $this$writeCategory.method_10814(category.getName());
/* 30 */     $this$writeCategory.method_34062(category.getOffers(), FriendlyByteBufExtensionKt::writeCategory$lambda$10::writeCategory$lambda$11); } private static final void writeCategory$lambda$11(Function2 $tmp0, Object object, Offer object2) { Intrinsics.checkNotNullParameter($tmp0, "$tmp0"); $tmp0.invoke(object, object2); } private static final Unit writeCategory$lambda$10(class_2540 buf, Offer offer) {
/* 31 */     Intrinsics.checkNotNull(buf); Intrinsics.checkNotNull(offer); writeOffer(buf, offer);
/* 32 */     return Unit.INSTANCE;
/*    */   }
/*    */   @NotNull
/* 35 */   public static final BigInteger readBigInt(@NotNull class_2540 $this$readBigInt) { Intrinsics.checkNotNullParameter($this$readBigInt, "<this>"); Intrinsics.checkNotNullExpressionValue($this$readBigInt.method_19772(), "readUtf(...)"); String str = $this$readBigInt.method_19772(); return new BigInteger(str); } @NotNull
/* 36 */   public static final class_2540 writeBigInt(@NotNull class_2540 $this$writeBigInt, @NotNull BigInteger bigInt) { Intrinsics.checkNotNullParameter($this$writeBigInt, "<this>"); Intrinsics.checkNotNullParameter(bigInt, "bigInt"); Intrinsics.checkNotNullExpressionValue($this$writeBigInt.method_10814(bigInt.toString()), "writeUtf(...)"); return $this$writeBigInt.method_10814(bigInt.toString()); } @NotNull
/*    */   public static final Offer readOffer(@NotNull class_2540 $this$readOffer) {
/* 38 */     Intrinsics.checkNotNullParameter($this$readOffer, "<this>"); return new Offer(BufferUtilsKt.readItemStack((class_9129)$this$readOffer), readBigInt($this$readOffer), $this$readOffer.readInt());
/*    */   } public static final void writeOffer(@NotNull class_2540 $this$writeOffer, @NotNull Offer offer) {
/* 40 */     Intrinsics.checkNotNullParameter($this$writeOffer, "<this>"); Intrinsics.checkNotNullParameter(offer, "offer"); BufferUtilsKt.writeItemStack((class_9129)$this$writeOffer, offer.getItem());
/* 41 */     writeBigInt($this$writeOffer, offer.getPrice());
/* 42 */     $this$writeOffer.method_53002(offer.getStock());
/*    */   }
/*    */ }


/* Location:              C:\Users\carar\AppData\Roaming\ModrinthApp\profiles\COBBLEVERSE - Pokemon Adventure [Cobblemon]\mods\CobbleDollars-fabric-2.0.0+Beta-5.1+1.21.1.jar!\fr\harmex\cobbledollars\commo\\utils\extensions\FriendlyByteBufExtensionKt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */