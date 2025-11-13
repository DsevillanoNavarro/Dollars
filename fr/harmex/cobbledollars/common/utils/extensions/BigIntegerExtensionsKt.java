/*    */ package fr.harmex.cobbledollars.common.utils.extensions;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import java.math.BigDecimal;
/*    */ import java.math.BigInteger;
/*    */ import kotlin.jvm.internal.Intrinsics;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ @Metadata(mv = {2, 0, 0}, k = 2, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\030\002\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\002\b\b\032\023\020\002\032\004\030\0010\001*\0020\000¢\006\004\b\002\020\003\032\033\020\007\032\0020\006*\0020\0012\b\b\002\020\005\032\0020\004¢\006\004\b\007\020\b\032\033\020\t\032\0020\006*\0020\0012\b\b\002\020\005\032\0020\004¢\006\004\b\t\020\b\032!\020\f\032\0020\001*\0020\0012\006\020\n\032\0020\0012\006\020\013\032\0020\001¢\006\004\b\f\020\r¨\006\016"}, d2 = {"Lcom/mojang/brigadier/StringReader;", "Ljava/math/BigInteger;", "readBigInt", "(Lcom/mojang/brigadier/StringReader;)Ljava/math/BigInteger;", "", "dollarSign", "Lnet/minecraft/class_5250;", "format", "(Ljava/math/BigInteger;Z)Lnet/minecraft/class_5250;", "formatFull", "min", "max", "clamp", "(Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;)Ljava/math/BigInteger;", "common"})
/*    */ public final class BigIntegerExtensionsKt {
/*    */   @Nullable
/*    */   public static final BigInteger readBigInt(@NotNull StringReader $this$readBigInt) {
/* 12 */     Intrinsics.checkNotNullParameter($this$readBigInt, "<this>"); Intrinsics.checkNotNullExpressionValue($this$readBigInt.readString(), "readString(...)"); return MiscUtilsKt.parseBigIntegerOrNull($this$readBigInt.readString());
/*    */   } @NotNull
/*    */   public static final class_5250 format(@NotNull BigInteger $this$format, boolean dollarSign) {
/* 15 */     Intrinsics.checkNotNullParameter($this$format, "<this>"); String[] arrayOfString1 = new String[22]; arrayOfString1[0] = ""; arrayOfString1[1] = "K"; arrayOfString1[2] = "M"; arrayOfString1[3] = "B"; arrayOfString1[4] = "T"; arrayOfString1[5] = "Q"; arrayOfString1[6] = "Qi"; arrayOfString1[7] = "Sx"; arrayOfString1[8] = "Sp"; arrayOfString1[9] = "O"; arrayOfString1[10] = "N"; arrayOfString1[11] = "D"; arrayOfString1[12] = "UD"; arrayOfString1[13] = "DD"; arrayOfString1[14] = "TD"; arrayOfString1[15] = "QD"; arrayOfString1[16] = "QiD"; arrayOfString1[17] = "SxD"; arrayOfString1[18] = "SpD"; arrayOfString1[19] = "OcD"; arrayOfString1[20] = "ND"; arrayOfString1[21] = "Vg"; String[] suffixes = arrayOfString1;
/* 16 */     BigDecimal value = new BigDecimal($this$format);
/* 17 */     int magnitude = 0;
/*    */     
/* 19 */     while (value.abs().compareTo(new BigDecimal("1000")) >= 0 && magnitude < suffixes.length - 1) {
/* 20 */       value = value.divide(new BigDecimal("1000"));
/* 21 */       magnitude++;
/*    */     } 
/* 23 */     value = value.setScale(3 - value.toBigInteger().toString().length() - suffixes[magnitude].length() - 1, RoundingMode.DOWN);
/* 24 */     value = value.stripTrailingZeros();
/*    */     
/* 26 */     return MiscUtilsKt.toComponent((dollarSign ? "$ " : "") + (dollarSign ? "$ " : "") + value.toPlainString());
/*    */   } @NotNull
/*    */   public static final class_5250 formatFull(@NotNull BigInteger $this$formatFull, boolean dollarSign) {
/* 29 */     Intrinsics.checkNotNullParameter($this$formatFull, "<this>"); return MiscUtilsKt.toComponent((dollarSign ? "$ " : "") + (dollarSign ? "$ " : ""));
/*    */   } @NotNull
/*    */   public static final BigInteger clamp(@NotNull BigInteger $this$clamp, @NotNull BigInteger min, @NotNull BigInteger max) {
/* 32 */     Intrinsics.checkNotNullParameter($this$clamp, "<this>"); Intrinsics.checkNotNullParameter(min, "min"); Intrinsics.checkNotNullParameter(max, "max"); Intrinsics.checkNotNullExpressionValue($this$clamp.max(min).min(max), "min(...)"); return $this$clamp.max(min).min(max);
/*    */   }
/*    */ }


/* Location:              C:\Users\carar\AppData\Roaming\ModrinthApp\profiles\COBBLEVERSE - Pokemon Adventure [Cobblemon]\mods\CobbleDollars-fabric-2.0.0+Beta-5.1+1.21.1.jar!\fr\harmex\cobbledollars\commo\\utils\extensions\BigIntegerExtensionsKt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */