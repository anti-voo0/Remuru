package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import androidx.compose.ui.unit.c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0012\u001a\u00020\u0011*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013Js\u0010\"\u001a\u00020!*\u00020\u00142\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010%\u001a\u00020\u0019*\u00020\u00072\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u000f*\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010(Jt\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u000f2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020!0+H\u0082\b¢\u0006\u0004\b-\u0010.JW\u00102\u001a\u00020!2\u0006\u0010/\u001a\u00020\u00162\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0004\b2\u00103JW\u00108\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\u001dH\u0002¢\u0006\u0004\b8\u00109JG\u0010;\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010<J_\u0010=\u001a\u00020\u001d2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b=\u0010>JG\u0010@\u001a\u00020!2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u001d2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001dH\u0002¢\u0006\u0004\b@\u0010AJ+\u0010C\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010B\u001a\u00020\u000fH\u0002¢\u0006\u0004\bC\u0010DJO\u0010F\u001a\u00020!2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u00107\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010E\u001a\u00020\u000fH\u0002¢\u0006\u0004\bF\u0010GJ?\u0010O\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u00192\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\bQ\u0010RJ?\u0010S\u001a\u00020!2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0015j\b\u0012\u0004\u0012\u00020\u0019`\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0004\bS\u0010TJ7\u0010W\u001a\u00020\u001d2\u0006\u0010U\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u001dH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010\\\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020Y2\u0006\u0010\u000e\u001a\u00020[H\u0002¢\u0006\u0004\b\\\u0010]J)\u0010^\u001a\u00020\u0011*\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020[H\u0016¢\u0006\u0004\b^\u0010_J)\u0010c\u001a\u00020\u001d*\u00020`2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020a0\n2\u0006\u0010b\u001a\u00020\u001dH\u0016¢\u0006\u0004\bc\u0010dJ)\u0010f\u001a\u00020\u001d*\u00020`2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020a0\n2\u0006\u0010e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bf\u0010dJ)\u0010g\u001a\u00020\u001d*\u00020`2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020a0\n2\u0006\u0010b\u001a\u00020\u001dH\u0016¢\u0006\u0004\bg\u0010dJ)\u0010h\u001a\u00020\u001d*\u00020`2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020a0\n2\u0006\u0010e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bh\u0010dR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010iR\u0014\u0010k\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010j¨\u0006l"}, d2 = {"Landroidx/compose/foundation/layout/h3;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/layout/c3;", "flexBoxConfigState", "<init>", "(Landroidx/compose/runtime/d9;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/foundation/layout/u8;", "flexBoxConfig", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/foundation/layout/w7;", "constraints", "", "isHorizontal", "Landroidx/compose/ui/layout/g1;", "q", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/foundation/layout/u8;Ljava/util/List;JZ)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/t2$a;", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/layout/o3;", "Lkotlin/collections/ArrayList;", "lines", "Landroidx/compose/foundation/layout/w8;", "items", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "layoutWidth", "layoutHeight", "mainAxisGap", "", "y", "(Landroidx/compose/ui/layout/t2$a;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/compose/ui/unit/x;Landroidx/compose/foundation/layout/u8;IIIZ)V", "measurable", "n", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;ZJ)Landroidx/compose/foundation/layout/w8;", "x", "(Landroidx/compose/foundation/layout/u8;J)Z", "crossAxisGap", "needsUpfrontCrossAxisCalculation", "Lkotlin/Function1;", "updateTotalCrossSize", "i", "(Landroidx/compose/foundation/layout/u8;Ljava/util/ArrayList;JIIZLkotlin/jvm/functions/Function1;)Ljava/util/ArrayList;", "line", "currentLineHypotheticalMainAxisSize", "remainingCrossAxisSize", "A", "(Landroidx/compose/foundation/layout/o3;Ljava/util/ArrayList;Landroidx/compose/foundation/layout/u8;IZJI)V", "startIndex", "endIndex", "hypotheticalLineSize", "containerMainAxisSize", "C", "(ZLjava/util/ArrayList;Landroidx/compose/foundation/layout/u8;IIII)I", "totalLinesCrossSize", "h", "(Landroidx/compose/foundation/layout/u8;Ljava/util/ArrayList;JII)I", "t", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/compose/foundation/layout/u8;IZJ)I", "totalCrossAxisSpace", "l", "(Landroidx/compose/foundation/layout/u8;ILjava/util/ArrayList;II)V", "isReverse", "D", "(Ljava/util/ArrayList;Z)I", "isMainAxisReverse", "z", "(Ljava/util/ArrayList;Landroidx/compose/foundation/layout/u8;ILandroidx/compose/foundation/layout/o3;IZ)V", "flexConfig", "itemBaseline", "lineMaxAboveBaseline", "itemCrossAxisSize", "lineCrossAxisSize", "Landroidx/compose/foundation/layout/x2;", "containerAlignItems", "j", "(Landroidx/compose/foundation/layout/w8;IIIII)I", "p", "(Landroidx/compose/foundation/layout/u8;Landroidx/compose/ui/unit/x;)Z", "k", "(Ljava/util/ArrayList;Landroidx/compose/foundation/layout/u8;Landroidx/compose/foundation/layout/o3;I)V", "item", "shouldStretch", "u", "(Landroidx/compose/foundation/layout/w8;Landroidx/compose/foundation/layout/u8;IZI)I", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/c;", "B", "(Landroidx/compose/foundation/layout/c3;Landroidx/compose/ui/unit/e;J)Landroidx/compose/foundation/layout/u8;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/layout/u8;", "resolvedFlexBoxConfig", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxMeasurePolicy\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 3 FlexBox.kt\nandroidx/compose/foundation/layout/FlexDirection$Companion\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignSelf$Companion\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 8 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 9 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 10 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 13 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 14 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignContent$Companion\n+ 15 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 16 FlexBox.kt\nandroidx/compose/foundation/layout/FlexJustifyContent$Companion\n*L\n1#1,2499:1\n417#1,9:2514\n427#1:2524\n428#1,2:2528\n430#1,3:2541\n434#1,20:2545\n454#1,9:2566\n464#1,21:2576\n2050#2:2500\n2050#2:2503\n2053#2:2530\n2056#2:2599\n2053#2:2681\n2053#2:2698\n2050#2:2712\n2056#2:2801\n2056#2:2805\n2056#2:2807\n2050#2:2835\n2050#2:2838\n2059#2:2850\n2050#2:2856\n2050#2:2861\n2053#2:2869\n2053#2:2917\n2050#2:2942\n2053#2:2963\n2053#2:2993\n2050#2:3023\n2053#2:3031\n2053#2:3079\n2050#2:3104\n2053#2:3125\n2053#2:3155\n1304#3:2501\n1322#3:2502\n1304#3:2504\n1322#3:2505\n1304#3:2713\n1322#3:2714\n1322#3:2833\n1330#3:2834\n1304#3:2836\n1322#3:2837\n1304#3:2839\n1322#3:2840\n1304#3:2857\n1322#3:2858\n1304#3:2862\n1322#3:2863\n1304#3:2943\n1322#3:2944\n1304#3:3024\n1322#3:3025\n1304#3:3105\n1322#3:3106\n35#4,3:2506\n39#4:2511\n71#4,3:2525\n75#4:2575\n169#4,12:2602\n35#4,3:2658\n39#4:2673\n71#4,3:2695\n75#4:2711\n35#4,5:2770\n35#4,3:2776\n39#4:2797\n134#4,2:2881\n35#4,5:2883\n136#4:2888\n35#4,5:2893\n35#4,3:2909\n39#4:2939\n35#4,3:2955\n39#4:2985\n134#4,2:3005\n35#4,5:3007\n136#4:3012\n35#4,5:3017\n134#4,2:3043\n35#4,5:3045\n136#4:3050\n35#4,5:3055\n35#4,3:3071\n39#4:3101\n35#4,3:3117\n39#4:3147\n134#4,2:3167\n35#4,5:3169\n136#4:3174\n35#4,5:3179\n1481#5:2509\n1474#5:2510\n1474#5:2788\n1458#5:2789\n1458#5:2816\n1462#5:2818\n1466#5:2820\n1470#5:2822\n1474#5:2824\n1481#5:2826\n1462#5:2827\n1462#5:2828\n1466#5:2829\n1470#5:2830\n1474#5:2831\n1481#5:2832\n1458#5:2852\n1011#6,2:2512\n175#7:2523\n169#7:2544\n172#7:2597\n172#7:2598\n172#7:2601\n166#7:2614\n166#7:2615\n166#7,4:2616\n172#7,4:2630\n172#7,4:2644\n169#7:2676\n169#7:2677\n175#7:2693\n175#7:2694\n169#7:2709\n169#7:2715\n172#7:2767\n172#7:2768\n175#7:2775\n172#7:2792\n1367#8,10:2531\n1376#8:2600\n1367#8,10:2682\n1367#8,10:2699\n1376#8:2802\n1376#8:2806\n1376#8:2808\n1367#8,10:2870\n1367#8,10:2918\n1367#8,10:2964\n1367#8,10:2994\n1367#8,10:3032\n1367#8,10:3080\n1367#8,10:3126\n1367#8,10:3156\n105#9:2565\n101#9,10:2620\n101#9,10:2634\n101#9,10:2648\n105#9:2678\n105#9:2710\n105#9:2769\n105#9:2796\n110#9:2859\n110#9:2860\n2474#10,12:2661\n2474#10,12:2716\n2474#10,12:2728\n2474#10,9:2740\n2483#10,3:2750\n2474#10,9:2753\n2483#10,3:2763\n2474#10,9:2779\n2483#10,3:2793\n2474#10,9:2841\n2483#10,3:2853\n1142#10,5:2864\n1147#10:2880\n1148#10,4:2889\n1152#10:2898\n1163#10,10:2899\n1173#10,5:2912\n1178#10,11:2928\n1189#10,2:2940\n1163#10,10:2945\n1173#10,5:2958\n1178#10,11:2974\n1189#10,2:2986\n1142#10,5:2988\n1147#10:3004\n1148#10,4:3013\n1152#10:3022\n1142#10,5:3026\n1147#10:3042\n1148#10,4:3051\n1152#10:3060\n1163#10,10:3061\n1173#10,5:3074\n1178#10,11:3090\n1189#10,2:3102\n1163#10,10:3107\n1173#10,5:3120\n1178#10,11:3136\n1189#10,2:3148\n1142#10,5:3150\n1147#10:3166\n1148#10,4:3175\n1152#10:3184\n1#11:2674\n128#12:2675\n1416#13:2679\n1423#13:2680\n1416#13:2790\n1404#13:2817\n1408#13:2819\n1412#13:2821\n1416#13:2823\n1423#13:2825\n1423#13:2851\n1533#14:2692\n1533#14:2766\n1533#14:2791\n1548#14:2798\n1540#14:2799\n1519#14:2800\n1526#14:2803\n1548#14:2804\n27#15:2749\n27#15:2762\n1607#16:2809\n1599#16:2810\n1614#16:2811\n1585#16:2812\n1592#16:2813\n1607#16:2814\n1614#16:2815\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxMeasurePolicy\n*L\n231#1:2514,9\n231#1:2524\n231#1:2528,2\n231#1:2541,3\n231#1:2545,20\n231#1:2566,9\n231#1:2576,21\n183#1:2500\n189#1:2503\n231#1:2530\n278#1:2599\n403#1:2681\n429#1:2698\n500#1:2712\n782#1:2801\n785#1:2805\n789#1:2807\n910#1:2835\n927#1:2838\n932#1:2850\n977#1:2856\n1039#1:2861\n1040#1:2869\n1044#1:2917\n1062#1:2942\n1063#1:2963\n1072#1:2993\n1085#1:3023\n1086#1:3031\n1090#1:3079\n1108#1:3104\n1109#1:3125\n1118#1:3155\n183#1:2501\n183#1:2502\n189#1:2504\n189#1:2505\n500#1:2713\n500#1:2714\n906#1:2833\n907#1:2834\n910#1:2836\n910#1:2837\n927#1:2839\n927#1:2840\n977#1:2857\n977#1:2858\n1039#1:2862\n1039#1:2863\n1062#1:2943\n1062#1:2944\n1085#1:3024\n1085#1:3025\n1108#1:3105\n1108#1:3106\n209#1:2506,3\n209#1:2511\n231#1:2525,3\n231#1:2575\n283#1:2602,12\n325#1:2658,3\n325#1:2673\n427#1:2695,3\n427#1:2711\n693#1:2770,5\n715#1:2776,3\n715#1:2797\n1040#1:2881,2\n1040#1:2883,5\n1040#1:2888\n1040#1:2893,5\n1044#1:2909,3\n1044#1:2939\n1063#1:2955,3\n1063#1:2985\n1072#1:3005,2\n1072#1:3007,5\n1072#1:3012\n1072#1:3017,5\n1086#1:3043,2\n1086#1:3045,5\n1086#1:3050\n1086#1:3055,5\n1090#1:3071,3\n1090#1:3101\n1109#1:3117,3\n1109#1:3147\n1118#1:3167,2\n1118#1:3169,5\n1118#1:3174\n1118#1:3179,5\n213#1:2509\n214#1:2510\n726#1:2788\n727#1:2789\n872#1:2816\n877#1:2818\n878#1:2820\n879#1:2822\n880#1:2824\n881#1:2826\n882#1:2827\n887#1:2828\n888#1:2829\n889#1:2830\n890#1:2831\n891#1:2832\n932#1:2852\n222#1:2512,2\n231#1:2523\n231#1:2544\n245#1:2597\n272#1:2598\n280#1:2601\n283#1:2614\n285#1:2615\n286#1:2616,4\n293#1:2630,4\n296#1:2644,4\n379#1:2676\n384#1:2677\n405#1:2693\n425#1:2694\n432#1:2709\n506#1:2715\n676#1:2767\n683#1:2768\n713#1:2775\n746#1:2792\n231#1:2531,10\n278#1:2600\n403#1:2682,10\n429#1:2699,10\n782#1:2802\n785#1:2806\n789#1:2808\n1040#1:2870,10\n1044#1:2918,10\n1063#1:2964,10\n1072#1:2994,10\n1086#1:3032,10\n1090#1:3080,10\n1109#1:3126,10\n1118#1:3156,10\n231#1:2565\n286#1:2620,10\n293#1:2634,10\n296#1:2648,10\n392#1:2678\n453#1:2710\n690#1:2769\n756#1:2796\n985#1:2859\n990#1:2860\n339#1:2661,12\n533#1:2716,12\n550#1:2728,12\n590#1:2740,9\n590#1:2750,3\n626#1:2753,9\n626#1:2763,3\n717#1:2779,9\n717#1:2793,3\n928#1:2841,9\n928#1:2853,3\n1040#1:2864,5\n1040#1:2880\n1040#1:2889,4\n1040#1:2898\n1044#1:2899,10\n1044#1:2912,5\n1044#1:2928,11\n1044#1:2940,2\n1063#1:2945,10\n1063#1:2958,5\n1063#1:2974,11\n1063#1:2986,2\n1072#1:2988,5\n1072#1:3004\n1072#1:3013,4\n1072#1:3022\n1086#1:3026,5\n1086#1:3042\n1086#1:3051,4\n1086#1:3060\n1090#1:3061,10\n1090#1:3074,5\n1090#1:3090,11\n1090#1:3102,2\n1109#1:3107,10\n1109#1:3120,5\n1109#1:3136,11\n1109#1:3148,2\n1118#1:3150,5\n1118#1:3166\n1118#1:3175,4\n1118#1:3184\n376#1:2675\n401#1:2679\n402#1:2680\n728#1:2790\n877#1:2817\n878#1:2819\n879#1:2821\n880#1:2823\n881#1:2825\n932#1:2851\n404#1:2692\n675#1:2766\n729#1:2791\n775#1:2798\n776#1:2799\n782#1:2800\n783#1:2803\n784#1:2804\n593#1:2749\n632#1:2762\n819#1:2809\n820#1:2810\n822#1:2811\n828#1:2812\n829#1:2813\n830#1:2814\n831#1:2815\n*E\n"})
final class h3 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<c3> f10011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u8 f10012b = new u8();

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxMeasurePolicy\n*L\n1#1,102:1\n222#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(((w8) t10).l0()), Integer.valueOf(((w8) t11).l0()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h3(@qd.l androidx.compose.runtime.d9<? extends c3> d9Var) {
        this.f10011a = d9Var;
    }

    private final void A(o3 o3Var, ArrayList<w8> arrayList, u8 u8Var, int i10, boolean z10, long j10, int i11) {
        o3Var.j(C(u8Var.S() == 0 || u8Var.S() == 2, arrayList, u8Var, o3Var.f(), o3Var.c(), i10, androidx.compose.ui.unit.c.p(j10)));
        if (z10) {
            k(arrayList, u8Var, o3Var, i11);
        }
    }

    private final u8 B(c3 c3Var, androidx.compose.ui.unit.e eVar, long j10) {
        this.f10012b.j0(eVar, j10);
        c3Var.getClass();
        return this.f10012b;
    }

    private final int C(boolean z10, ArrayList<w8> arrayList, u8 u8Var, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z11;
        ArrayList<w8> arrayList2 = arrayList;
        int i15 = i10;
        int i16 = i13;
        int i17 = i11 - i15;
        int iH0 = i17 > 0 ? u8Var.h0() * (i17 - 1) : 0;
        if (i16 == Integer.MAX_VALUE) {
            if (i15 < 0 || i15 > arrayList2.size()) {
                StringBuilder sbA = androidx.camera.camera2.internal.o3.a("fromIndex (", i15, ") is out of bounds [0, ");
                sbA.append(arrayList2.size());
                sbA.append(']');
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            if (i11 < 0 || i11 > arrayList2.size()) {
                StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("toIndex (", i11, ") is out of bounds [0, ");
                sbA2.append(arrayList2.size());
                sbA2.append(']');
                throw new IndexOutOfBoundsException(sbA2.toString());
            }
            while (i15 < i11) {
                w8 w8Var = arrayList2.get(i15);
                w8Var.b1(w8Var.Z());
                iH0 += w8Var.t0();
                i15++;
            }
            return iH0;
        }
        boolean z12 = i12 < i16;
        if (i15 < 0 || i15 > arrayList2.size()) {
            StringBuilder sbA3 = androidx.camera.camera2.internal.o3.a("fromIndex (", i15, ") is out of bounds [0, ");
            sbA3.append(arrayList.size());
            sbA3.append(']');
            throw new IndexOutOfBoundsException(sbA3.toString());
        }
        if (i11 < 0 || i11 > arrayList2.size()) {
            StringBuilder sbA4 = androidx.camera.camera2.internal.o3.a("toIndex (", i11, ") is out of bounds [0, ");
            sbA4.append(arrayList.size());
            sbA4.append(']');
            throw new IndexOutOfBoundsException(sbA4.toString());
        }
        int iT0 = 0;
        int iT = 0;
        float fR0 = 0.0f;
        float fW = 0.0f;
        int i18 = 0;
        float fR02 = 0.0f;
        for (int i19 = i15; i19 < i11; i19++) {
            w8 w8Var2 = arrayList2.get(i19);
            float fW2 = z12 ? w8Var2.W() : w8Var2.r0();
            if (fW2 != 0.0f && (z12 || w8Var2.T() >= w8Var2.Z())) {
                w8Var2.K0(false);
                i18++;
                iT = w8Var2.T() + iT;
                fR0 += fW2;
                if (z12) {
                    fW = w8Var2.W() + fW;
                } else {
                    fR02 = (w8Var2.r0() * w8Var2.T()) + fR02;
                }
            } else {
                w8Var2.b1(w8Var2.Z());
                w8Var2.K0(true);
                iT0 += w8Var2.t0();
            }
        }
        int iT02 = 0;
        float f10 = ((i16 - iH0) - iT0) - iT;
        float f11 = 1.0f;
        if (z12) {
            float f12 = i16 - ((iH0 + iT0) + iT);
            if (fR0 < 1.0f) {
                float f13 = f10 * fR0;
                if (Math.abs(f13) < Math.abs(f12)) {
                    f12 = f13;
                }
            }
            if (i15 < 0 || i15 > arrayList2.size()) {
                StringBuilder sbA5 = androidx.camera.camera2.internal.o3.a("fromIndex (", i15, ") is out of bounds [0, ");
                sbA5.append(arrayList2.size());
                sbA5.append(']');
                throw new IndexOutOfBoundsException(sbA5.toString());
            }
            if (i11 < 0 || i11 > arrayList2.size()) {
                StringBuilder sbA6 = androidx.camera.camera2.internal.o3.a("toIndex (", i11, ") is out of bounds [0, ");
                sbA6.append(arrayList2.size());
                sbA6.append(']');
                throw new IndexOutOfBoundsException(sbA6.toString());
            }
            while (i15 < i11) {
                w8 w8Var3 = arrayList2.get(i15);
                if (!w8Var3.w0()) {
                    int iRound = Math.round((fW > 0.0f ? w8Var3.W() / fW : 0.0f) * f12);
                    f12 -= iRound;
                    fW -= w8Var3.W();
                    w8Var3.b1(w8Var3.T() + iRound);
                    iT02 = w8Var3.t0() + iT02;
                }
                i15++;
            }
        } else {
            int i20 = 0;
            int iT03 = 0;
            boolean z13 = true;
            while (z13 && i20 < i17) {
                i20++;
                if (i18 == 0) {
                    iT02 = 0;
                    break;
                }
                float f14 = i16 - ((iH0 + iT0) + iT);
                if (fR0 < f11) {
                    float f15 = f10 * fR0;
                    if (Math.abs(f15) < Math.abs(f14)) {
                        f14 = f15;
                    }
                }
                float fAbs = Math.abs(f14);
                if (i15 < 0 || i15 > arrayList2.size()) {
                    StringBuilder sbA7 = androidx.camera.camera2.internal.o3.a("fromIndex (", i15, ") is out of bounds [0, ");
                    sbA7.append(arrayList.size());
                    sbA7.append(']');
                    throw new IndexOutOfBoundsException(sbA7.toString());
                }
                if (i11 < 0 || i11 > arrayList2.size()) {
                    StringBuilder sbA8 = androidx.camera.camera2.internal.o3.a("toIndex (", i11, ") is out of bounds [0, ");
                    sbA8.append(arrayList.size());
                    sbA8.append(']');
                    throw new IndexOutOfBoundsException(sbA8.toString());
                }
                int i21 = i15;
                float fT = fAbs;
                float f16 = fR02;
                z13 = false;
                iT03 = 0;
                while (i21 < i11) {
                    w8 w8Var4 = arrayList2.get(i21);
                    if (w8Var4.w0()) {
                        i14 = i17;
                        z11 = true;
                    } else {
                        float fR03 = w8Var4.r0() * w8Var4.T();
                        int iRound2 = Math.round((f16 > 0.0f ? fR03 / f16 : 0.0f) * fT);
                        int iT2 = w8Var4.T() - iRound2;
                        i14 = i17;
                        float f17 = fT;
                        int iJ0 = w8Var4.j0(z10);
                        if (iT2 < iJ0) {
                            z11 = true;
                            w8Var4.K0(true);
                            f16 -= fR03;
                            w8Var4.b1(iJ0);
                            i18--;
                            iT0 += iJ0;
                            iT -= w8Var4.T();
                            fR02 -= fR03;
                            fR0 -= w8Var4.r0();
                            fT = f17 - (w8Var4.T() - iJ0);
                            z13 = true;
                        } else {
                            z11 = true;
                            fT = f17 - iRound2;
                            f16 -= fR03;
                            w8Var4.b1(iT2);
                            iT03 = w8Var4.t0() + iT03;
                        }
                    }
                    i21++;
                    arrayList2 = arrayList;
                    i17 = i14;
                }
                arrayList2 = arrayList;
                i16 = i13;
                f11 = 1.0f;
            }
            iT02 = iT03;
        }
        return iH0 + iT0 + iT02;
    }

    private final int D(ArrayList<o3> arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        int iL = z10 ? 0 : CollectionsKt.L(arrayList);
        return arrayList.get(iL).b() + arrayList.get(iL).a();
    }

    public static Unit f(t2.a aVar) {
        return Unit.f107790a;
    }

    private final int h(u8 u8Var, ArrayList<o3> arrayList, long j10, int i10, int i11) {
        if (u8Var.z() == 3 && androidx.compose.ui.unit.c.q(j10) != Integer.MAX_VALUE && !arrayList.isEmpty() && arrayList.size() != 1) {
            int size = (arrayList.size() - 1) * i11;
            int iQ = androidx.compose.ui.unit.c.q(j10);
            if (i10 + size < iQ) {
                int i12 = (iQ - i10) - size;
                if (i12 < 0) {
                    i12 = 0;
                }
                int size2 = i12 / arrayList.size();
                int size3 = arrayList.size();
                int i13 = i10;
                int iA = 0;
                for (int i14 = 0; i14 < size3; i14++) {
                    o3 o3Var = arrayList.get(i14);
                    o3Var.h(iA);
                    o3Var.g(o3Var.a() + size2);
                    iA += o3Var.a() + i11;
                    i13 += size2;
                }
                return i13;
            }
        }
        return i10;
    }

    private final ArrayList<o3> i(u8 u8Var, ArrayList<w8> arrayList, long j10, int i10, int i11, boolean z10, Function1<? super Integer, Unit> function1) {
        ArrayList<o3> arrayList2 = new ArrayList<>(8);
        o3 o3Var = new o3();
        int iO = androidx.compose.ui.unit.c.o(j10);
        int size = arrayList.size();
        o3 o3Var2 = o3Var;
        int iA = iO;
        int i12 = 0;
        int iZ = 0;
        int iA2 = 0;
        int iA3 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            w8 w8Var = arrayList.get(i13);
            if (!(u8Var.Z() == 1 || u8Var.Z() == 2) || i13 <= i12 || w8Var.Z() + iZ <= androidx.compose.ui.unit.c.p(j10)) {
                iZ = w8Var.Z() + i10 + iZ;
            } else {
                o3Var2.l(i12);
                o3Var2.i(i13);
                A(o3Var2, arrayList, u8Var, iZ - i10, z10, j10, iA);
                iA2 += o3Var2.a();
                o3Var2.h(iA3);
                iA3 += o3Var2.a() + i11;
                iA -= o3Var2.a() + i11;
                if (iA < 0) {
                    iA = 0;
                }
                arrayList2.add(o3Var2);
                o3 o3Var3 = new o3();
                iZ = w8Var.Z() + i10;
                o3Var2 = o3Var3;
                i12 = i13;
            }
        }
        if (i12 < arrayList.size()) {
            o3Var2.l(i12);
            o3Var2.i(arrayList.size());
            A(o3Var2, arrayList, u8Var, iZ - i10, z10, j10, iA);
            iA2 += o3Var2.a();
            o3Var2.h(iA3);
            arrayList2.add(o3Var2);
        }
        function1.invoke(Integer.valueOf(iA2));
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int j(w8 w8Var, int i10, int i11, int i12, int i13, int i14) {
        int iW;
        if (w8Var.w() != 0) {
            iW = w8Var.w();
        } else if (i14 != 0) {
            iW = i14 == 1 ? 2 : i14 == 2 ? 3 : i14 == 3 ? 4 : i14 == 4 ? 5 : 1;
        }
        if (iW == 1) {
            return 0;
        }
        if (iW == 2) {
            return i13 - i12;
        }
        if (iW == 3) {
            return (i13 - i12) / 2;
        }
        if (iW == 4 || iW != 5 || i10 == Integer.MIN_VALUE) {
            return 0;
        }
        return i11 - i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void k(ArrayList<w8> arrayList, u8 u8Var, o3 o3Var, int i10) {
        int iP;
        int iY0;
        boolean z10 = u8Var.S() == 0 || u8Var.S() == 2;
        int iF = o3Var.f();
        int iC = o3Var.c();
        if (iF < 0 || iF > arrayList.size()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("fromIndex (", iF, ") is out of bounds [0, ");
            sbA.append(arrayList.size());
            sbA.append(']');
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (iC < 0 || iC > arrayList.size()) {
            StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("toIndex (", iC, ") is out of bounds [0, ");
            sbA2.append(arrayList.size());
            sbA2.append(']');
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        int iMax = 0;
        int iMax2 = 0;
        int iMax3 = 0;
        while (iF < iC) {
            w8 w8Var = arrayList.get(iF);
            if (w8Var.Y() || (u8Var.G() == 4 && w8Var.w() == 0)) {
                u(w8Var, u8Var, 0, false, i10);
                androidx.compose.ui.layout.t2 t2VarQ0 = w8Var.q0();
                Intrinsics.m(t2VarQ0);
                int iG = w8Var.G(t2VarQ0, u8Var);
                w8Var.z0(iG);
                iMax = Math.max(iMax, iG);
                iMax3 = Math.max(iMax3, w8Var.P() - iG);
                iP = iMax + iMax3;
            } else if (z10) {
                androidx.compose.ui.layout.e1 e1VarH0 = w8Var.h0();
                iY0 = e1VarH0 != null ? e1VarH0.r0(w8Var.t0()) : 0;
                w8Var.E0(iY0);
                iP = w8Var.P();
            } else {
                androidx.compose.ui.layout.e1 e1VarH02 = w8Var.h0();
                if (e1VarH02 != null) {
                    iY0 = e1VarH02.Y0(w8Var.t0());
                }
                w8Var.E0(iY0);
                iP = w8Var.P();
            }
            iMax2 = Math.max(iMax2, iP);
            iF++;
        }
        o3Var.k(iMax);
        o3Var.g(iMax2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l(u8 u8Var, int i10, ArrayList<o3> arrayList, int i11, int i12) {
        if (arrayList.isEmpty() || arrayList.size() == 1) {
            return;
        }
        int size = (i10 - i11) - ((arrayList.size() - 1) * i12);
        int iZ = u8Var.z();
        int size2 = iZ == 5 ? size / arrayList.size() : iZ == 4 ? size / (arrayList.size() - 1) : 0;
        int iZ2 = u8Var.z();
        if (iZ2 == 1) {
            if (u8Var.Z() == 2) {
                size = 0;
            }
        } else if (iZ2 == 2) {
            size /= 2;
        } else if (iZ2 == 5) {
            size = size2 / 2;
        } else if (u8Var.Z() != 2) {
        }
        IntProgression intProgressionQ1 = u8Var.Z() == 2 ? RangesKt.q1(CollectionsKt.K(arrayList)) : CollectionsKt.K(arrayList);
        int iJ = intProgressionQ1.j();
        int iL = intProgressionQ1.l();
        int iM = intProgressionQ1.m();
        if ((iM <= 0 || iJ > iL) && (iM >= 0 || iL > iJ)) {
            return;
        }
        while (true) {
            o3 o3Var = arrayList.get(iJ);
            o3Var.h(size);
            size += o3Var.a() + size2 + i12;
            if (iJ == iL) {
                return;
            } else {
                iJ += iM;
            }
        }
    }

    private final w8 n(androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, boolean z10, long j10) {
        Object objI = e1Var.i();
        a3 a3Var = objI instanceof a3 ? (a3) objI : null;
        w8 w8Var = new w8();
        if (a3Var != null) {
            w8Var.x0(h1Var, j10);
            a3Var.gc().a(w8Var);
        }
        w8Var.U0(e1Var);
        int iJ0 = w8Var.j0(z10);
        int iF8 = z2.j(w8Var.O()) ? h1Var.f8(z2.g(w8Var.O())) : z2.k(w8Var.O()) ? (androidx.compose.ui.unit.c.p(j10) == Integer.MAX_VALUE || Float.isNaN(z2.g(w8Var.O()))) ? w8Var.e0(z10) : (int) (z2.g(w8Var.O()) * androidx.compose.ui.unit.c.p(j10)) : z2.i(w8Var.O()) ? w8Var.e0(z10) : w8Var.e0(z10);
        w8Var.H0(iF8);
        if (iF8 >= iJ0) {
            iJ0 = iF8;
        }
        w8Var.M0(iJ0);
        w8Var.b1(w8Var.Z());
        return w8Var;
    }

    private final boolean p(u8 u8Var, androidx.compose.ui.unit.x xVar) {
        boolean z10 = u8Var.S() == 2 || u8Var.S() == 3;
        return ((u8Var.S() == 0 || u8Var.S() == 2) && xVar == androidx.compose.ui.unit.x.Rtl) ? !z10 : z10;
    }

    private final androidx.compose.ui.layout.g1 q(final androidx.compose.ui.layout.h1 h1Var, final u8 u8Var, List<? extends androidx.compose.ui.layout.e1> list, long j10, final boolean z10) {
        int i10;
        ArrayList<w8> arrayList;
        boolean z11;
        int i11;
        o3 o3Var;
        int i12;
        int i13;
        int i14;
        ArrayList<w8> arrayList2;
        boolean z12;
        o3 o3Var2;
        int iZ;
        int i15;
        h3 h3Var = this;
        ArrayList<w8> arrayList3 = new ArrayList<>(list.size());
        long j11 = j10;
        boolean zX = h3Var.x(u8Var, j11);
        int size = list.size();
        boolean z13 = zX;
        int i16 = 0;
        boolean z14 = false;
        while (true) {
            i10 = 1;
            if (i16 >= size) {
                break;
            }
            w8 w8VarN = h3Var.n(h1Var, list.get(i16), z10, j11);
            if (w8VarN.l0() != 0) {
                z14 = true;
            }
            if (w8VarN.w() == 5 || w8VarN.w() == 4) {
                z13 = true;
            }
            arrayList3.add(w8VarN);
            i16++;
            h3Var = this;
            j11 = j10;
        }
        if (z14 && arrayList3.size() > 1) {
            CollectionsKt.r0(arrayList3, new a());
        }
        final int iH0 = u8Var.h0();
        int iW = u8Var.w();
        final ArrayList<o3> arrayList4 = new ArrayList<>(8);
        o3 o3Var3 = new o3();
        int iO = androidx.compose.ui.unit.c.o(j10);
        int size2 = arrayList3.size();
        int i17 = iO;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int iA = 0;
        o3 o3Var4 = o3Var3;
        int i21 = 0;
        while (i21 < size2) {
            w8 w8Var = arrayList3.get(i21);
            if (!(u8Var.Z() == 1 || u8Var.Z() == 2) || i21 <= i18 || w8Var.Z() + i19 <= androidx.compose.ui.unit.c.p(j10)) {
                i15 = i20;
                o3Var2 = o3Var4;
                z12 = z13;
                i14 = i21;
                arrayList2 = arrayList3;
                iZ = w8Var.Z() + iH0 + i19;
            } else {
                o3Var4.l(i18);
                o3Var4.i(i21);
                int i22 = i20;
                ArrayList<w8> arrayList5 = arrayList3;
                boolean z15 = z13;
                i14 = i21;
                A(o3Var4, arrayList5, u8Var, i19 - iH0, z15, j10, i17);
                o3 o3Var5 = o3Var4;
                arrayList2 = arrayList5;
                z12 = z15;
                iA += o3Var5.a();
                o3Var5.h(i22);
                int iA2 = o3Var5.a() + iW + i22;
                int iA3 = i17 - (o3Var5.a() + iW);
                if (iA3 < 0) {
                    iA3 = 0;
                }
                arrayList4.add(o3Var5);
                o3Var2 = new o3();
                iZ = w8Var.Z() + iH0;
                i15 = iA2;
                i17 = iA3;
                i18 = i14;
            }
            i19 = iZ;
            int i23 = i14 + 1;
            arrayList3 = arrayList2;
            z13 = z12;
            o3Var4 = o3Var2;
            i21 = i23;
            i20 = i15;
        }
        int i24 = i20;
        ArrayList<w8> arrayList6 = arrayList3;
        o3 o3Var6 = o3Var4;
        boolean z16 = z13;
        if (i18 < arrayList6.size()) {
            o3Var6.l(i18);
            o3Var6.i(arrayList6.size());
            i11 = 2;
            A(o3Var6, arrayList6, u8Var, i19 - iH0, z16, j10, i17);
            arrayList = arrayList6;
            z11 = z16;
            iA += o3Var6.a();
            o3Var6.h(i24);
            arrayList4.add(o3Var6);
        } else {
            arrayList = arrayList6;
            z11 = z16;
            i11 = 2;
        }
        int i25 = iA;
        if (arrayList4.size() == 1) {
            arrayList4.get(0).g(Math.max(arrayList4.get(0).a(), androidx.compose.ui.unit.c.q(j10)));
        }
        final ArrayList<w8> arrayList7 = arrayList;
        int iT = t(arrayList4, arrayList7, u8Var, h(u8Var, arrayList4, j10, i25, iW), z11, j10);
        l(u8Var, Math.max(iT, androidx.compose.ui.unit.c.q(j10)), arrayList4, iT, iW);
        int iMax = Math.max(D(arrayList4, u8Var.Z() == i11), androidx.compose.ui.unit.c.q(j10));
        if (arrayList4.isEmpty()) {
            o3Var = null;
        } else {
            o3Var = arrayList4.get(0);
            int iD = o3Var.d();
            int iL = CollectionsKt.L(arrayList4);
            if (1 <= iL) {
                while (true) {
                    o3 o3Var7 = arrayList4.get(i10);
                    int iD2 = o3Var7.d();
                    if (iD < iD2) {
                        o3Var = o3Var7;
                        iD = iD2;
                    }
                    if (i10 == iL) {
                        break;
                    }
                    i10++;
                }
            }
        }
        o3 o3Var8 = o3Var;
        int iMax2 = Math.max(o3Var8 != null ? o3Var8.d() : androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.r(j10));
        int iR = androidx.compose.ui.unit.c.r(j10);
        int iP = androidx.compose.ui.unit.c.p(j10);
        if (iMax2 < iR) {
            iMax2 = iR;
        }
        if (iMax2 <= iP) {
            iP = iMax2;
        }
        if (z10) {
            int iQ = androidx.compose.ui.unit.c.q(j10);
            int iO2 = androidx.compose.ui.unit.c.o(j10);
            if (iMax < iQ) {
                iMax = iQ;
            }
            if (iMax <= iO2) {
                iO2 = iMax;
            }
            i13 = iO2;
            i12 = iP;
        } else {
            int iQ2 = androidx.compose.ui.unit.c.q(j10);
            int iO3 = androidx.compose.ui.unit.c.o(j10);
            if (iMax < iQ2) {
                iMax = iQ2;
            }
            if (iMax <= iO3) {
                iO3 = iMax;
            }
            i12 = iO3;
            i13 = iP;
        }
        final int i26 = i12;
        final int i27 = i13;
        return androidx.compose.ui.layout.h1.h8(h1Var, i12, i13, null, new Function1() { // from class: androidx.compose.foundation.layout.g3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h3.r(this.f9951a, arrayList4, arrayList7, h1Var, u8Var, i26, i27, iH0, z10, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(h3 h3Var, ArrayList arrayList, ArrayList arrayList2, androidx.compose.ui.layout.h1 h1Var, u8 u8Var, int i10, int i11, int i12, boolean z10, t2.a aVar) {
        h3Var.y(aVar, arrayList, arrayList2, h1Var.getLayoutDirection(), u8Var, i10, i11, i12, z10);
        return Unit.f107790a;
    }

    private final int t(ArrayList<o3> arrayList, ArrayList<w8> arrayList2, u8 u8Var, int i10, boolean z10, long j10) {
        int iA;
        h3 h3Var;
        int i11;
        int iO = androidx.compose.ui.unit.c.o(j10);
        int size = arrayList.size();
        int i12 = i10;
        int iA2 = iO;
        for (int i13 = 0; i13 < size; i13++) {
            o3 o3Var = arrayList.get(i13);
            int iA3 = z10 ? o3Var.a() : 0;
            int iF = o3Var.f();
            int iC = o3Var.c();
            if (iF < 0 || iF > arrayList2.size()) {
                StringBuilder sbA = androidx.camera.camera2.internal.o3.a("fromIndex (", iF, ") is out of bounds [0, ");
                sbA.append(arrayList2.size());
                sbA.append(']');
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            if (iC < 0 || iC > arrayList2.size()) {
                StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("toIndex (", iC, ") is out of bounds [0, ");
                sbA2.append(arrayList2.size());
                sbA2.append(']');
                throw new IndexOutOfBoundsException(sbA2.toString());
            }
            int iMax = iA3;
            for (int i14 = iF; i14 < iC; i14++) {
                w8 w8Var = arrayList2.get(i14);
                if (w8Var.q0() == null) {
                    boolean z11 = w8Var.w() == 4 || (w8Var.w() == 0 && (u8Var.G() == 3 || u8Var.z() == 3));
                    if (z11) {
                        iA = o3Var.a();
                        i11 = 1;
                        h3Var = this;
                    } else {
                        iA = 0;
                        h3Var = this;
                        i11 = 1;
                    }
                    int iU = h3Var.u(w8Var, u8Var, iA, z11, iA2);
                    if (!z10) {
                        iMax = Math.max(iMax, iU);
                    }
                    if (arrayList.size() == i11) {
                        iMax = Math.max(iMax, androidx.compose.ui.unit.c.q(j10));
                    }
                } else if (!z10) {
                    iMax = Math.max(iMax, w8Var.P());
                }
            }
            if (!z10) {
                o3Var.g(iMax);
                i12 += iMax;
            }
            iA2 = (iA2 - o3Var.a()) - u8Var.w();
            if (iA2 < 0) {
                iA2 = 0;
            }
        }
        return z10 ? i10 : i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int u(w8 w8Var, u8 u8Var, int i10, boolean z10, int i11) {
        long jB;
        int iW1;
        int iT1 = 0;
        boolean z11 = u8Var.S() == 0 || u8Var.S() == 2;
        if (!z10 || i10 <= 0) {
            jB = z11 ? androidx.compose.ui.unit.c.f37204b.b(w8Var.t0(), w8Var.t0(), 0, i11) : androidx.compose.ui.unit.c.f37204b.a(0, i11, w8Var.t0(), w8Var.t0());
        } else {
            c.a aVar = androidx.compose.ui.unit.c.f37204b;
            int iT0 = z11 ? w8Var.t0() : i10 > i11 ? i11 : i10;
            if (!z11) {
                i10 = w8Var.t0();
            } else if (i10 > i11) {
                i10 = i11;
            }
            jB = aVar.c(iT0, i10);
        }
        androidx.compose.ui.layout.e1 e1VarH0 = w8Var.h0();
        w8Var.Z0(e1VarH0 != null ? e1VarH0.Z0(jB) : null);
        if (z11) {
            androidx.compose.ui.layout.t2 t2VarQ0 = w8Var.q0();
            iW1 = t2VarQ0 != null ? t2VarQ0.t1() : 0;
        } else {
            androidx.compose.ui.layout.t2 t2VarQ02 = w8Var.q0();
            if (t2VarQ02 != null) {
                iW1 = t2VarQ02.w1();
            }
        }
        w8Var.E0(iW1);
        if (z11) {
            androidx.compose.ui.layout.t2 t2VarQ03 = w8Var.q0();
            if (t2VarQ03 != null) {
                iT1 = t2VarQ03.w1();
            }
        } else {
            androidx.compose.ui.layout.t2 t2VarQ04 = w8Var.q0();
            if (t2VarQ04 != null) {
                iT1 = t2VarQ04.t1();
            }
        }
        w8Var.P0(iT1);
        return w8Var.P();
    }

    private static final Unit w(t2.a aVar) {
        return Unit.f107790a;
    }

    private final boolean x(u8 u8Var, long j10) {
        return u8Var.G() == 3 || u8Var.G() == 4 || ((u8Var.Z() == 1 || u8Var.Z() == 2) && u8Var.z() == 3 && androidx.compose.ui.unit.c.o(j10) != Integer.MAX_VALUE);
    }

    private final void y(t2.a aVar, ArrayList<o3> arrayList, ArrayList<w8> arrayList2, androidx.compose.ui.unit.x xVar, u8 u8Var, int i10, int i11, int i12, boolean z10) {
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            o3 o3Var = arrayList.get(i13);
            z(arrayList2, u8Var, z10 ? i10 : i11, o3Var, i12, p(u8Var, xVar));
            int iF = o3Var.f();
            int iC = o3Var.c();
            if (iF < 0 || iF > arrayList2.size()) {
                StringBuilder sbA = androidx.camera.camera2.internal.o3.a("fromIndex (", iF, ") is out of bounds [0, ");
                sbA.append(arrayList2.size());
                sbA.append(']');
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            if (iC < 0 || iC > arrayList2.size()) {
                StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("toIndex (", iC, ") is out of bounds [0, ");
                sbA2.append(arrayList2.size());
                sbA2.append(']');
                throw new IndexOutOfBoundsException(sbA2.toString());
            }
            while (iF < iC) {
                w8 w8Var = arrayList2.get(iF);
                int iC0 = z10 ? w8Var.c0() : w8Var.S();
                int iS = z10 ? w8Var.S() : w8Var.c0();
                androidx.compose.ui.layout.t2 t2VarQ0 = w8Var.q0();
                if (t2VarQ0 != null) {
                    t2.a.e0(aVar, t2VarQ0, iC0, iS, 0.0f, 4, null);
                }
                iF++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void z(ArrayList<w8> arrayList, u8 u8Var, int i10, o3 o3Var, int i11, boolean z10) {
        int i12;
        int iC = o3Var.c() - o3Var.f();
        if (iC == 0) {
            return;
        }
        int iD = i10 - o3Var.d();
        int iW = u8Var.W();
        if (iW == 4) {
            i12 = iD / iC;
        } else if (iW == 3) {
            i12 = iC > 1 ? iD / (iC - 1) : 0;
        } else if (iW == 5) {
            i12 = iD / (iC + 1);
        }
        int iW2 = u8Var.W();
        if (iW2 == 1) {
            if (z10) {
                iD = 0;
            }
        } else if (iW2 == 2) {
            iD /= 2;
        } else if (iW2 == 4) {
            iD = i12 / 2;
        } else if (iW2 == 5) {
            iD = i12;
        } else if (!z10) {
        }
        IntProgression intProgressionK0 = z10 ? RangesKt.k0(o3Var.c() - 1, o3Var.f()) : RangesKt.W1(o3Var.f(), o3Var.c());
        int iJ = intProgressionK0.j();
        int iL = intProgressionK0.l();
        int iM = intProgressionK0.m();
        if ((iM <= 0 || iJ > iL) && (iM >= 0 || iL > iJ)) {
            return;
        }
        while (true) {
            w8 w8Var = arrayList.get(iJ);
            w8Var.Q0(iD);
            iD += w8Var.t0() + i12 + i11;
            w8Var.F0(o3Var.b() + j(w8Var, w8Var.z(), o3Var.e(), w8Var.P(), o3Var.a(), u8Var.G()));
            if (iJ == iL) {
                return;
            } else {
                iJ += iM;
            }
        }
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        if (list.isEmpty()) {
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new f3(), 4, null);
        }
        u8 u8VarB = B(this.f10011a.getValue(), h1Var, j10);
        return q(h1Var, u8VarB, list, w7.d(j10, (u8VarB.S() == 0 || u8VarB.S() == 2) ? e7.Horizontal : e7.Vertical), u8VarB.S() == 0 || u8VarB.S() == 2);
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int i11;
        u8 u8VarB = B(this.f10011a.getValue(), b0Var, androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        if (u8VarB.S() == 0 || u8VarB.S() == 2) {
            if (!list.isEmpty()) {
                int iH0 = u8VarB.h0();
                int iW = u8VarB.w();
                int size = list.size();
                int i12 = 0;
                int iMax = 0;
                int i13 = 0;
                while (i < size) {
                    androidx.compose.ui.layout.a0 a0Var = list.get(i);
                    int iU0 = a0Var.U0(Integer.MAX_VALUE);
                    int iK0 = a0Var.K0(iU0);
                    if (!(u8VarB.Z() == 1 || u8VarB.Z() == 2) || i13 == 0 || i13 + iU0 <= i10) {
                        i11 = iU0 + iH0 + i13;
                        iMax = Math.max(iMax, iK0);
                    } else {
                        i11 = iU0 + iH0;
                        i12 = iMax + iW + i12;
                        iMax = iK0;
                    }
                    i13 = i11;
                    i++;
                }
                return i12 + iMax;
            }
        } else if (!list.isEmpty()) {
            int iH02 = u8VarB.h0();
            if (u8VarB.Z() == 1 || u8VarB.Z() == 2) {
                int size2 = list.size();
                int iMax2 = 0;
                while (i < size2) {
                    iMax2 = Math.max(iMax2, list.get(i).K0(i10));
                    i++;
                }
                return iMax2;
            }
            int size3 = list.size();
            int iK02 = 0;
            for (int i14 = 0; i14 < size3; i14++) {
                iK02 += list.get(i14).K0(i10);
            }
            int size4 = list.size() - 1;
            return ((size4 >= 0 ? size4 : 0) * iH02) + iK02;
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int i11;
        u8 u8VarB = B(this.f10011a.getValue(), b0Var, androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        if (u8VarB.S() == 0 || u8VarB.S() == 2) {
            if (!list.isEmpty()) {
                int iH0 = u8VarB.h0();
                if (u8VarB.Z() == 1 || u8VarB.Z() == 2) {
                    int size = list.size();
                    int iMax = 0;
                    while (i < size) {
                        iMax = Math.max(iMax, list.get(i).U0(i10));
                        i++;
                    }
                    return iMax;
                }
                int size2 = list.size();
                int iU0 = 0;
                for (int i12 = 0; i12 < size2; i12++) {
                    iU0 += list.get(i12).U0(i10);
                }
                int size3 = list.size() - 1;
                return ((size3 >= 0 ? size3 : 0) * iH0) + iU0;
            }
        } else if (!list.isEmpty()) {
            int iH02 = u8VarB.h0();
            int iW = u8VarB.w();
            int size4 = list.size();
            int i13 = 0;
            int iMax2 = 0;
            int i14 = 0;
            while (i < size4) {
                androidx.compose.ui.layout.a0 a0Var = list.get(i);
                int iK0 = a0Var.K0(Integer.MAX_VALUE);
                int iU02 = a0Var.U0(iK0);
                if (!(u8VarB.Z() == 1 || u8VarB.Z() == 2) || i14 == 0 || i14 + iK0 <= i10) {
                    i11 = iK0 + iH02 + i14;
                    iMax2 = Math.max(iMax2, iU02);
                } else {
                    i11 = iK0 + iH02;
                    i13 = iMax2 + iW + i13;
                    iMax2 = iU02;
                }
                i14 = i11;
                i++;
            }
            return i13 + iMax2;
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int i11;
        u8 u8VarB = B(this.f10011a.getValue(), b0Var, androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        if (u8VarB.S() == 0 || u8VarB.S() == 2) {
            if (!list.isEmpty()) {
                int iH0 = u8VarB.h0();
                int iW = u8VarB.w();
                int size = list.size();
                int i12 = 0;
                int iMax = 0;
                int i13 = 0;
                while (i < size) {
                    androidx.compose.ui.layout.a0 a0Var = list.get(i);
                    int iY0 = a0Var.Y0(Integer.MAX_VALUE);
                    int iR0 = a0Var.r0(iY0);
                    if (!(u8VarB.Z() == 1 || u8VarB.Z() == 2) || i13 == 0 || i13 + iY0 <= i10) {
                        i11 = iY0 + iH0 + i13;
                        iMax = Math.max(iMax, iR0);
                    } else {
                        i11 = iY0 + iH0;
                        i12 = iMax + iW + i12;
                        iMax = iR0;
                    }
                    i13 = i11;
                    i++;
                }
                return i12 + iMax;
            }
        } else if (!list.isEmpty()) {
            int iH02 = u8VarB.h0();
            if (u8VarB.Z() == 1 || u8VarB.Z() == 2) {
                int size2 = list.size();
                int iMax2 = 0;
                while (i < size2) {
                    iMax2 = Math.max(iMax2, list.get(i).r0(i10));
                    i++;
                }
                return iMax2;
            }
            int size3 = list.size();
            int iR02 = 0;
            for (int i14 = 0; i14 < size3; i14++) {
                iR02 += list.get(i14).r0(i10);
            }
            int size4 = list.size() - 1;
            return ((size4 >= 0 ? size4 : 0) * iH02) + iR02;
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int i11;
        u8 u8VarB = B(this.f10011a.getValue(), b0Var, androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        if (u8VarB.S() == 0 || u8VarB.S() == 2) {
            if (!list.isEmpty()) {
                int iH0 = u8VarB.h0();
                if (u8VarB.Z() == 1 || u8VarB.Z() == 2) {
                    int size = list.size();
                    int iMax = 0;
                    while (i < size) {
                        iMax = Math.max(iMax, list.get(i).Y0(i10));
                        i++;
                    }
                    return iMax;
                }
                int size2 = list.size();
                int iY0 = 0;
                for (int i12 = 0; i12 < size2; i12++) {
                    iY0 += list.get(i12).Y0(i10);
                }
                int size3 = list.size() - 1;
                return ((size3 >= 0 ? size3 : 0) * iH0) + iY0;
            }
        } else if (!list.isEmpty()) {
            int iH02 = u8VarB.h0();
            int iW = u8VarB.w();
            int size4 = list.size();
            int i13 = 0;
            int iMax2 = 0;
            int i14 = 0;
            while (i < size4) {
                androidx.compose.ui.layout.a0 a0Var = list.get(i);
                int iR0 = a0Var.r0(Integer.MAX_VALUE);
                int iY02 = a0Var.Y0(iR0);
                if (!(u8VarB.Z() == 1 || u8VarB.Z() == 2) || i14 == 0 || i14 + iR0 <= i10) {
                    i11 = iR0 + iH02 + i14;
                    iMax2 = Math.max(iMax2, iY02);
                } else {
                    i11 = iR0 + iH02;
                    i13 = iMax2 + iW + i13;
                    iMax2 = iY02;
                }
                i14 = i11;
                i++;
            }
            return i13 + iMax2;
        }
        return 0;
    }
}