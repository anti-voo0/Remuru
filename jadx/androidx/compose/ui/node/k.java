package androidx.compose.ui.node;

import androidx.collection.j3;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.f3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DelegatableNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a:\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0013\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a8\u0010\u0015\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\u0015\u0010\n\u001a8\u0010\u0016\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0080\b¢\u0006\u0004\b\u0016\u0010\n\u001a0\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a:\u0010\u0019\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\u0019\u0010\n\u001a0\u0010\u001a\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\u001a\u0010\u0018\u001a>\u0010\u001e\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\u001e\u0010\u0018\u001a>\u0010\u001f\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\u001f\u0010\u0018\u001a>\u0010 \u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b \u0010\u0018\u001aR\u0010\"\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b\"\u0010#\u001aJ\u0010%\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u001c2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b%\u0010&\u001a<\u0010(\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010'\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b(\u0010)\u001a<\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010*\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b+\u0010,\u001a0\u0010.\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u001b\u0018\u0001*\u00020-*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0080\b¢\u0006\u0004\b.\u0010/\u001aH\u00100\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b0\u0010\n\u001aH\u00101\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b1\u0010\n\u001aH\u00102\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005H\u0080\b¢\u0006\u0004\b2\u0010\n\u001aH\u00103\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b3\u0010\n\u001a\u001f\u00104\u001a\u00020\u0003*\u00020\u00002\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0000¢\u0006\u0004\b4\u00105\u001a\u001f\u00108\u001a\u000207*\u00020\u00002\n\u00106\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0000¢\u0006\u0004\b8\u00109\u001a\u0013\u0010:\u001a\u00020\r*\u00020\u0000H\u0000¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010=\u001a\u00020<*\u00020\u0000H\u0000¢\u0006\u0004\b=\u0010>\u001a\u0013\u0010@\u001a\u00020?*\u00020\u0000H\u0000¢\u0006\u0004\b@\u0010A\u001a\u0011\u0010B\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\bB\u0010C\u001a\u0011\u0010E\u001a\u00020D*\u00020\u0000¢\u0006\u0004\bE\u0010F\u001a\u0011\u0010H\u001a\u00020G*\u00020\u0000¢\u0006\u0004\bH\u0010I\u001a\u0011\u0010K\u001a\u00020J*\u00020\u0000¢\u0006\u0004\bK\u0010L\u001a\u0011\u0010N\u001a\u00020M*\u00020\u0000¢\u0006\u0004\bN\u0010O\u001a\u0011\u0010P\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\bP\u0010C\u001a\u0011\u0010Q\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\bQ\u0010C\u001a\u0011\u0010R\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\bR\u0010C\u001a\u0019\u0010U\u001a\u00020\u0007*\u00020\u00002\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010V\u001a\u0013\u0010X\u001a\u0004\u0018\u00010W*\u00020\u0000¢\u0006\u0004\bX\u0010Y\u001a\u0015\u0010[\u001a\u0004\u0018\u00010Z*\u00020\u0006H\u0000¢\u0006\u0004\b[\u0010\\\u001a>\u0010]\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b]\u0010^\u001aF\u0010`\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010_\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\b¢\u0006\u0004\b`\u0010a\u001a\u001d\u0010b\u001a\u0004\u0018\u00010\u0006*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fH\u0002¢\u0006\u0004\bb\u0010c\"\u0018\u0010f\u001a\u00020\u0003*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bd\u0010e¨\u0006g"}, d2 = {"Landroidx/compose/ui/node/j;", "", "mask", "", "includeSelf", "Lkotlin/Function1;", "Landroidx/compose/ui/g0$d;", "", "block", "E", "(Landroidx/compose/ui/node/j;IZLkotlin/jvm/functions/Function1;)V", "q", "(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/l0;", "zOrder", "Landroidx/compose/runtime/collection/d;", "k", "(Landroidx/compose/ui/node/l0;Z)Landroidx/compose/runtime/collection/d;", "node", "c", "(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V", "I", "X", "N", "(Landroidx/compose/ui/node/j;ILkotlin/jvm/functions/Function1;)V", "O", "L", "T", "Landroidx/compose/ui/node/o1;", "type", "U", "Q", "M", "includeDelegates", "G", "(Landroidx/compose/ui/node/j;IZZLkotlin/jvm/functions/Function1;)V", "untilType", "R", "(Landroidx/compose/ui/node/j;IILkotlin/jvm/functions/Function1;)V", "", "d", "(Landroidx/compose/ui/node/j;IZ)Ljava/util/List;", "Landroidx/collection/j3;", "C", "(Landroidx/compose/ui/node/j;IZ)Landroidx/collection/j3;", "", "r", "(Landroidx/compose/ui/node/j;I)Ljava/lang/Object;", "J", "S", "Y", "V", "l", "(Landroidx/compose/ui/node/j;I)Z", "kind", "Landroidx/compose/ui/node/m1;", "u", "(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;", "z", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/semantics/u;", "B", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/semantics/u;", "Landroidx/compose/ui/node/z1;", "A", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;", "t", "(Landroidx/compose/ui/node/j;)V", "Landroidx/compose/ui/unit/e;", "v", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/graphics/f3;", "w", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/graphics/f3;", "Landroidx/compose/ui/unit/x;", "y", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/layout/j0;", "x", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;", "o", "n", "m", "Lo0/g;", "delta", "i", "(Landroidx/compose/ui/node/j;J)V", "Landroidx/compose/ui/layout/j;", "j", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j;", "Landroidx/compose/ui/node/g0;", "f", "(Landroidx/compose/ui/g0$d;)Landroidx/compose/ui/node/g0;", "g", "(Landroidx/compose/ui/g0$d;ILkotlin/jvm/functions/Function1;)V", "dispatchToDelegates", "h", "(Landroidx/compose/ui/g0$d;IZLkotlin/jvm/functions/Function1;)V", "s", "(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;", "p", "(Landroidx/compose/ui/node/j;)Z", "isDelegationRoot", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDelegatableNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 8 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n*L\n1#1,633:1\n220#1:667\n221#1,10:672\n220#1:690\n221#1,6:695\n573#1:701\n586#1,12:702\n602#1,2:715\n604#1,8:720\n612#1,9:731\n621#1,8:743\n228#1,3:751\n213#1,8:754\n221#1,6:766\n573#1:772\n586#1,12:773\n602#1,2:786\n604#1,8:791\n612#1,9:802\n621#1,8:814\n228#1,3:822\n233#1:825\n234#1,4:830\n573#1:834\n586#1,12:835\n602#1,2:848\n604#1,8:853\n612#1,9:864\n621#1,8:876\n239#1,3:884\n101#1:887\n102#1,8:892\n586#1,12:900\n602#1,2:913\n604#1,8:918\n612#1,9:929\n621#1,8:941\n111#1,7:949\n101#1,9:956\n586#1,18:965\n604#1,8:986\n612#1,9:997\n621#1,8:1009\n111#1,7:1017\n101#1:1024\n102#1,8:1029\n573#1:1039\n586#1,12:1040\n602#1,2:1053\n604#1,8:1058\n612#1,9:1069\n621#1,8:1081\n111#1,7:1089\n269#1,6:1096\n101#1:1102\n102#1,8:1107\n586#1,12:1115\n602#1,2:1128\n604#1,8:1133\n612#1,9:1144\n621#1,8:1156\n111#1,7:1164\n269#1,6:1171\n101#1,9:1177\n586#1,18:1186\n604#1,8:1207\n612#1,9:1218\n621#1,8:1230\n111#1,7:1238\n269#1,6:1245\n101#1:1251\n102#1,8:1256\n586#1,12:1264\n602#1,2:1277\n604#1,8:1282\n612#1,9:1293\n621#1,8:1305\n111#1,7:1313\n269#1,6:1320\n101#1,9:1326\n586#1,18:1335\n604#1,8:1356\n612#1,9:1367\n621#1,8:1379\n111#1,7:1387\n269#1,6:1394\n101#1:1400\n102#1,8:1405\n586#1,12:1413\n602#1,2:1426\n604#1,8:1431\n612#1,9:1442\n621#1,8:1454\n111#1,7:1462\n159#1:1469\n160#1:1474\n161#1,3:1478\n164#1:1482\n165#1,9:1484\n573#1:1493\n586#1,12:1494\n602#1,2:1507\n604#1,17:1512\n621#1,8:1532\n174#1,6:1540\n159#1,2:1546\n161#1,3:1551\n164#1:1555\n165#1,9:1557\n573#1:1566\n586#1,18:1567\n604#1,17:1588\n621#1,8:1608\n174#1,6:1616\n573#1:1622\n586#1,12:1623\n602#1,2:1636\n604#1,8:1641\n612#1,9:1652\n621#1,8:1664\n159#1:1672\n160#1:1677\n161#1,3:1681\n164#1:1685\n165#1,9:1687\n573#1:1696\n586#1,12:1697\n602#1,2:1710\n604#1,8:1715\n612#1,9:1726\n621#1,8:1738\n174#1,6:1746\n573#1:1752\n586#1,12:1753\n602#1,2:1766\n604#1,8:1771\n612#1,9:1782\n621#1,8:1794\n159#1,2:1802\n161#1,3:1807\n164#1:1811\n165#1,9:1813\n573#1:1822\n586#1,12:1823\n602#1,2:1836\n604#1,8:1841\n612#1,9:1852\n621#1,8:1864\n174#1,6:1872\n190#1:1878\n191#1:1883\n192#1,3:1887\n195#1,6:1891\n573#1:1897\n586#1,12:1898\n602#1,2:1911\n604#1,8:1916\n612#1,9:1927\n621#1,8:1939\n201#1,8:1947\n190#1,2:1955\n192#1,9:1960\n573#1:1969\n586#1,18:1970\n604#1,8:1991\n612#1,9:2002\n621#1,8:2014\n201#1,8:2022\n190#1:2030\n191#1:2035\n192#1,3:2039\n195#1,6:2043\n573#1:2049\n586#1,12:2050\n602#1,2:2063\n604#1,8:2068\n612#1,9:2079\n621#1,8:2091\n201#1,8:2099\n190#1,2:2107\n192#1,9:2112\n573#1:2121\n586#1,18:2122\n604#1,8:2143\n612#1,9:2154\n621#1,8:2166\n201#1,8:2174\n93#1,9:2204\n102#1,8:2217\n111#1,7:2241\n586#1,12:2252\n602#1,2:2265\n604#1,8:2270\n612#1,9:2281\n621#1,8:2293\n57#2,4:634\n57#2,4:638\n57#2,4:650\n57#2,4:659\n57#2,4:668\n57#2,4:682\n57#2,4:686\n57#2,4:691\n57#2,4:762\n57#2,4:826\n57#2,4:888\n57#2,4:1025\n57#2,4:1103\n57#2,4:1252\n57#2,4:1401\n57#2,4:1470\n57#2,4:1673\n57#2,4:1879\n57#2,4:2031\n78#2,5:2182\n78#2,5:2187\n57#2,4:2192\n57#2,4:2197\n57#2,4:2213\n448#3,8:642\n519#3:657\n44#3:658\n519#3:666\n519#3:1481\n44#3:1483\n519#3:1554\n44#3:1556\n519#3:1684\n44#3:1686\n519#3:1810\n44#3:1812\n519#3:1890\n519#3:2042\n516#3:2312\n1107#4:654\n1085#4,2:655\n1107#4:663\n1085#4,2:664\n1107#4:728\n1085#4,2:729\n1107#4:799\n1085#4,2:800\n1107#4:861\n1085#4,2:862\n1107#4:926\n1085#4,2:927\n1107#4:994\n1085#4,2:995\n1107#4:1066\n1085#4,2:1067\n1107#4:1141\n1085#4,2:1142\n1107#4:1215\n1085#4,2:1216\n1107#4:1290\n1085#4,2:1291\n1107#4:1364\n1085#4,2:1365\n1107#4:1439\n1085#4,2:1440\n1107#4:1475\n1085#4,2:1476\n1107#4:1548\n1085#4,2:1549\n1107#4:1649\n1085#4,2:1650\n1107#4:1678\n1085#4,2:1679\n1107#4:1723\n1085#4,2:1724\n1107#4:1779\n1085#4,2:1780\n1107#4:1804\n1085#4,2:1805\n1107#4:1849\n1085#4,2:1850\n1107#4:1884\n1085#4,2:1885\n1107#4:1924\n1085#4,2:1925\n1107#4:1957\n1085#4,2:1958\n1107#4:1999\n1085#4,2:2000\n1107#4:2036\n1085#4,2:2037\n1107#4:2076\n1085#4,2:2077\n1107#4:2109\n1085#4,2:2110\n1107#4:2151\n1085#4,2:2152\n1107#4:2278\n1085#4,2:2279\n1107#4:2306\n1085#4,2:2307\n247#5:714\n247#5:785\n247#5:847\n247#5:912\n247#5:1037\n247#5:1038\n247#5:1052\n247#5:1127\n247#5:1276\n247#5:1425\n247#5:1506\n247#5:1635\n247#5:1709\n247#5:1765\n247#5:1835\n247#5:1910\n247#5:2062\n247#5:2226\n247#5:2234\n247#5:2249\n247#5:2251\n247#5:2264\n247#5:2301\n247#5:2305\n240#6,3:717\n243#6,3:740\n240#6,3:788\n243#6,3:811\n240#6,3:850\n243#6,3:873\n240#6,3:915\n243#6,3:938\n240#6,3:983\n243#6,3:1006\n240#6,3:1055\n243#6,3:1078\n240#6,3:1130\n243#6,3:1153\n240#6,3:1204\n243#6,3:1227\n240#6,3:1279\n243#6,3:1302\n240#6,3:1353\n243#6,3:1376\n240#6,3:1428\n243#6,3:1451\n240#6,3:1509\n243#6,3:1529\n240#6,3:1585\n243#6,3:1605\n240#6,3:1638\n243#6,3:1661\n240#6,3:1712\n243#6,3:1735\n240#6,3:1768\n243#6,3:1791\n240#6,3:1838\n243#6,3:1861\n240#6,3:1913\n243#6,3:1936\n240#6,3:1988\n243#6,3:2011\n240#6,3:2065\n243#6,3:2088\n240#6,3:2140\n243#6,3:2163\n240#6,6:2227\n240#6,6:2235\n240#6,3:2267\n243#6,3:2290\n240#6,3:2302\n243#6,3:2309\n83#7:2196\n167#7:2201\n99#7:2202\n167#7:2225\n99#7:2233\n83#7:2248\n83#7:2250\n55#8:2203\n*S KotlinDebug\n*F\n+ 1 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n*L\n213#1:667\n213#1:672,10\n246#1:690\n246#1:695,6\n246#1:701\n246#1:702,12\n246#1:715,2\n246#1:720,8\n246#1:731,9\n246#1:743,8\n246#1:751,3\n251#1:754,8\n251#1:766,6\n251#1:772\n251#1:773,12\n251#1:786,2\n251#1:791,8\n251#1:802,9\n251#1:814,8\n251#1:822,3\n256#1:825\n256#1:830,4\n256#1:834\n256#1:835,12\n256#1:848,2\n256#1:853,8\n256#1:864,9\n256#1:876,8\n256#1:884,3\n274#1:887\n274#1:892,8\n274#1:900,12\n274#1:913,2\n274#1:918,8\n274#1:929,9\n274#1:941,8\n274#1:949,7\n274#1:956,9\n274#1:965,18\n274#1:986,8\n274#1:997,9\n274#1:1009,8\n274#1:1017,7\n282#1:1024\n282#1:1029,8\n285#1:1039\n285#1:1040,12\n285#1:1053,2\n285#1:1058,8\n285#1:1069,9\n285#1:1081,8\n282#1:1089,7\n295#1:1096,6\n295#1:1102\n295#1:1107,8\n295#1:1115,12\n295#1:1128,2\n295#1:1133,8\n295#1:1144,9\n295#1:1156,8\n295#1:1164,7\n295#1:1171,6\n295#1:1177,9\n295#1:1186,18\n295#1:1207,8\n295#1:1218,9\n295#1:1230,8\n295#1:1238,7\n307#1:1245,6\n307#1:1251\n307#1:1256,8\n307#1:1264,12\n307#1:1277,2\n307#1:1282,8\n307#1:1293,9\n307#1:1305,8\n307#1:1313,7\n307#1:1320,6\n307#1:1326,9\n307#1:1335,18\n307#1:1356,8\n307#1:1367,9\n307#1:1379,8\n307#1:1387,7\n315#1:1394,6\n315#1:1400\n315#1:1405,8\n315#1:1413,12\n315#1:1426,2\n315#1:1431,8\n315#1:1442,9\n315#1:1454,8\n315#1:1462,7\n325#1:1469\n325#1:1474\n325#1:1478,3\n325#1:1482\n325#1:1484,9\n325#1:1493\n325#1:1494,12\n325#1:1507,2\n325#1:1512,17\n325#1:1532,8\n325#1:1540,6\n325#1:1546,2\n325#1:1551,3\n325#1:1555\n325#1:1557,9\n325#1:1566\n325#1:1567,18\n325#1:1588,17\n325#1:1608,8\n325#1:1616,6\n332#1:1622\n332#1:1623,12\n332#1:1636,2\n332#1:1641,8\n332#1:1652,9\n332#1:1664,8\n333#1:1672\n333#1:1677\n333#1:1681,3\n333#1:1685\n333#1:1687,9\n333#1:1696\n333#1:1697,12\n333#1:1710,2\n333#1:1715,8\n333#1:1726,9\n333#1:1738,8\n333#1:1746,6\n332#1:1752\n332#1:1753,12\n332#1:1766,2\n332#1:1771,8\n332#1:1782,9\n332#1:1794,8\n333#1:1802,2\n333#1:1807,3\n333#1:1811\n333#1:1813,9\n333#1:1822\n333#1:1823,12\n333#1:1836,2\n333#1:1841,8\n333#1:1852,9\n333#1:1864,8\n333#1:1872,6\n341#1:1878\n341#1:1883\n341#1:1887,3\n341#1:1891,6\n342#1:1897\n342#1:1898,12\n342#1:1911,2\n342#1:1916,8\n342#1:1927,9\n342#1:1939,8\n341#1:1947,8\n341#1:1955,2\n341#1:1960,9\n342#1:1969\n342#1:1970,18\n342#1:1991,8\n342#1:2002,9\n342#1:2014,8\n341#1:2022,8\n351#1:2030\n351#1:2035\n351#1:2039,3\n351#1:2043,6\n352#1:2049\n352#1:2050,12\n352#1:2063,2\n352#1:2068,8\n352#1:2079,9\n352#1:2091,8\n351#1:2099,8\n351#1:2107,2\n351#1:2112,9\n352#1:2121\n352#1:2122,18\n352#1:2143,8\n352#1:2154,9\n352#1:2166,8\n351#1:2174,8\n487#1:2204,9\n487#1:2217,8\n487#1:2241,7\n573#1:2252,12\n573#1:2265,2\n573#1:2270,8\n573#1:2281,9\n573#1:2293,8\n101#1:634,4\n121#1:638,4\n159#1:650,4\n190#1:659,4\n213#1:668,4\n220#1:682,4\n233#1:686,4\n246#1:691,4\n251#1:762,4\n256#1:826,4\n274#1:888,4\n282#1:1025,4\n295#1:1103,4\n307#1:1252,4\n315#1:1401,4\n325#1:1470,4\n333#1:1673,4\n341#1:1879,4\n351#1:2031,4\n366#1:2182,5\n374#1:2187,5\n408#1:2192,4\n412#1:2197,4\n487#1:2213,4\n151#1:642,8\n163#1:657\n164#1:658\n194#1:666\n325#1:1481\n325#1:1483\n325#1:1554\n325#1:1556\n333#1:1684\n333#1:1686\n333#1:1810\n333#1:1812\n341#1:1890\n351#1:2042\n631#1:2312\n160#1:654\n160#1:655,2\n191#1:663\n191#1:664,2\n246#1:728\n246#1:729,2\n251#1:799\n251#1:800,2\n256#1:861\n256#1:862,2\n274#1:926\n274#1:927,2\n274#1:994\n274#1:995,2\n285#1:1066\n285#1:1067,2\n295#1:1141\n295#1:1142,2\n295#1:1215\n295#1:1216,2\n307#1:1290\n307#1:1291,2\n307#1:1364\n307#1:1365,2\n315#1:1439\n315#1:1440,2\n325#1:1475\n325#1:1476,2\n325#1:1548\n325#1:1549,2\n332#1:1649\n332#1:1650,2\n333#1:1678\n333#1:1679,2\n333#1:1723\n333#1:1724,2\n332#1:1779\n332#1:1780,2\n333#1:1804\n333#1:1805,2\n333#1:1849\n333#1:1850,2\n341#1:1884\n341#1:1885,2\n342#1:1924\n342#1:1925,2\n341#1:1957\n341#1:1958,2\n342#1:1999\n342#1:2000,2\n351#1:2036\n351#1:2037,2\n352#1:2076\n352#1:2077,2\n351#1:2109\n351#1:2110,2\n352#1:2151\n352#1:2152,2\n573#1:2278\n573#1:2279,2\n611#1:2306\n611#1:2307,2\n246#1:714\n251#1:785\n256#1:847\n274#1:912\n283#1:1037\n284#1:1038\n285#1:1052\n295#1:1127\n307#1:1276\n315#1:1425\n325#1:1506\n332#1:1635\n333#1:1709\n332#1:1765\n333#1:1835\n342#1:1910\n352#1:2062\n488#1:2226\n504#1:2234\n532#1:2249\n539#1:2251\n573#1:2264\n597#1:2301\n604#1:2305\n246#1:717,3\n246#1:740,3\n251#1:788,3\n251#1:811,3\n256#1:850,3\n256#1:873,3\n274#1:915,3\n274#1:938,3\n274#1:983,3\n274#1:1006,3\n285#1:1055,3\n285#1:1078,3\n295#1:1130,3\n295#1:1153,3\n295#1:1204,3\n295#1:1227,3\n307#1:1279,3\n307#1:1302,3\n307#1:1353,3\n307#1:1376,3\n315#1:1428,3\n315#1:1451,3\n325#1:1509,3\n325#1:1529,3\n325#1:1585,3\n325#1:1605,3\n332#1:1638,3\n332#1:1661,3\n333#1:1712,3\n333#1:1735,3\n332#1:1768,3\n332#1:1791,3\n333#1:1838,3\n333#1:1861,3\n342#1:1913,3\n342#1:1936,3\n342#1:1988,3\n342#1:2011,3\n352#1:2065,3\n352#1:2088,3\n352#1:2140,3\n352#1:2163,3\n493#1:2227,6\n509#1:2235,6\n573#1:2267,3\n573#1:2290,3\n603#1:2302,3\n603#1:2309,3\n411#1:2196\n487#1:2201\n487#1:2202\n488#1:2225\n504#1:2233\n532#1:2248\n539#1:2250\n487#1:2203\n*E\n"})
public final class k {
    @qd.l
    public static final z1 A(@qd.l j jVar) {
        z1 z1VarK0 = z(jVar).K0();
        if (z1VarK0 != null) {
            return z1VarK0;
        }
        throw androidx.compose.ui.autofill.a.a("This node does not have an owner.");
    }

    @qd.l
    public static final androidx.compose.ui.semantics.u B(@qd.l j jVar) {
        return z(jVar);
    }

    public static final <T> j3<T> C(j jVar, int i10, boolean z10) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    public static j3 D(j jVar, int i10, boolean z10, int i11, Object obj) {
        k1 k1VarD0;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    public static final void E(@qd.l j jVar, int i10, boolean z10, @qd.l Function1<? super g0.d, Unit> function1) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        function1.invoke(dVarZ);
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    public static /* synthetic */ void F(j jVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        k1 k1VarD0;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        function1.invoke(dVarZ);
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    public static final <T> void G(j jVar, int i10, boolean z10, boolean z11, Function1<? super T, Unit> function1) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    public static void H(j jVar, int i10, boolean z10, boolean z11, Function1 function1, int i11, Object obj) {
        k1 k1VarD0;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    public static final void I(@qd.l j jVar, int i10, boolean z10, @qd.l Function1<? super g0.d, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarZb2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarZb2.yb() & i10) == 0) {
                c(dVar, dVarZb2, z10);
            } else {
                while (true) {
                    if (dVarZb2 == null) {
                        break;
                    }
                    if ((dVarZb2.Eb() & i10) != 0) {
                        function1.invoke(dVarZb2);
                        break;
                    }
                    dVarZb2 = dVarZb2.zb();
                }
            }
        }
    }

    public static final <T> void J(j jVar, int i10, boolean z10, Function1<? super T, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarZb2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarZb2.yb() & i10) == 0) {
                c(dVar, dVarZb2, z10);
            } else {
                while (dVarZb2 != null) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZb2 = dVarZb2.zb();
                }
            }
        }
    }

    public static void K(j jVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarZb2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarZb2.yb() & i10) == 0) {
                c(dVar, dVarZb2, z10);
            } else {
                while (dVarZb2 != null) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZb2 = dVarZb2.zb();
                }
            }
        }
    }

    public static final void L(@qd.l j jVar, int i10, @qd.l Function1<? super g0.d, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalAncestors called on an unattached node");
        }
        for (g0.d dVarHb = jVar.z().Hb(); dVarHb != null; dVarHb = dVarHb.Hb()) {
            if ((dVarHb.Eb() & i10) != 0) {
                function1.invoke(dVarHb);
            }
        }
    }

    public static final <T> void M(j jVar, int i10, Function1<? super T, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalAncestors called on an unattached node");
        }
        for (g0.d dVarHb = jVar.z().Hb(); dVarHb != null; dVarHb = dVarHb.Hb()) {
            if ((dVarHb.Eb() & i10) != 0) {
                Intrinsics.P();
                throw null;
            }
        }
    }

    public static final void N(@qd.l j jVar, int i10, @qd.l Function1<? super g0.d, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        if ((dVarZ.yb() & i10) != 0) {
            for (g0.d dVarZb = dVarZ.zb(); dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & i10) != 0) {
                    function1.invoke(dVarZb);
                }
            }
        }
    }

    public static final void O(@qd.l j jVar, int i10, boolean z10, @qd.l Function1<? super g0.d, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        if ((dVarZ.yb() & i10) == 0) {
            return;
        }
        if (!z10) {
            dVarZ = dVarZ.zb();
        }
        while (dVarZ != null) {
            if ((dVarZ.Eb() & i10) != 0) {
                function1.invoke(dVarZ);
            }
            dVarZ = dVarZ.zb();
        }
    }

    public static /* synthetic */ void P(j jVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        if ((dVarZ.yb() & i10) == 0) {
            return;
        }
        if (!z10) {
            dVarZ = dVarZ.zb();
        }
        while (dVarZ != null) {
            if ((dVarZ.Eb() & i10) != 0) {
                function1.invoke(dVarZ);
            }
            dVarZ = dVarZ.zb();
        }
    }

    public static final <T> void Q(j jVar, int i10, Function1<? super T, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        if ((dVarZ.yb() & i10) != 0) {
            for (g0.d dVarZb = dVarZ.zb(); dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
            }
        }
    }

    public static final <T> void R(j jVar, int i10, int i11, Function1<? super T, Unit> function1) {
        k1 k1VarD0;
        g0.d dVarZ = jVar.z();
        int i12 = i10 | i11;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ2 = jVar.z();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i12) != 0) {
                while (dVarZ2 != null) {
                    if ((dVarZ2.Eb() & i12) != 0) {
                        if (dVarZ2 != dVarZ && (dVarZ2.Eb() & i11) != 0) {
                            return;
                        }
                        if ((dVarZ2.Eb() & i10) != 0) {
                            Intrinsics.P();
                            throw null;
                        }
                    }
                    dVarZ2 = dVarZ2.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ2 = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    public static final <T> void S(j jVar, int i10, boolean z10, Function1<? super T, Unit> function1) {
        if (jVar.z() != null) {
            Intrinsics.P();
            throw null;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarZb2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarZb2.yb() & i10) == 0) {
                c(dVar, dVarZb2, z10);
            } else {
                while (dVarZb2 != null) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZb2 = dVarZb2.zb();
                }
            }
        }
    }

    public static void T(j jVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (jVar.z() != null) {
            Intrinsics.P();
            throw null;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarZb2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarZb2.yb() & i10) == 0) {
                c(dVar, dVarZb2, z10);
            } else {
                while (dVarZb2 != null) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZb2 = dVarZb2.zb();
                }
            }
        }
    }

    public static final <T> void U(j jVar, int i10, Function1<? super T, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        if ((dVarZ.yb() & i10) != 0) {
            while (dVarZ != null) {
                if ((dVarZ.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
                dVarZ = dVarZ.zb();
            }
        }
    }

    public static final <T> void V(j jVar, int i10, boolean z10, Function1<? super T, Unit> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & i10) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                }
            }
            c(dVar, dVar2, z10);
        }
    }

    public static void W(j jVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & i10) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                }
            }
            c(dVar, dVar2, z10);
        }
    }

    public static final void X(@qd.l j jVar, int i10, boolean z10, @qd.l Function1<? super g0.d, Boolean> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & i10) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & i10) == 0 || function1.invoke(dVarZb2).booleanValue()) {
                    }
                }
            }
            c(dVar, dVar2, z10);
        }
    }

    public static final <T> void Y(j jVar, int i10, boolean z10, Function1<? super T, Boolean> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & i10) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                }
            }
            c(dVar, dVar2, z10);
        }
    }

    public static void Z(j jVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            c(dVar, jVar.z(), z10);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & i10) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                }
            }
            c(dVar, dVar2, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(androidx.compose.runtime.collection.d<g0.d> dVar, g0.d dVar2, boolean z10) {
        androidx.compose.runtime.collection.d<l0> dVarK = k(z(dVar2), z10);
        int iJ = dVarK.J() - 1;
        l0[] l0VarArr = dVarK.f29587a;
        if (iJ < l0VarArr.length) {
            while (iJ >= 0) {
                dVar.add(l0VarArr[iJ].D0().l());
                iJ--;
            }
        }
    }

    public static final <T> List<T> d(j jVar, int i10, boolean z10) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    public static List e(j jVar, int i10, boolean z10, int i11, Object obj) {
        k1 k1VarD0;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = z10 ? jVar.z() : jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public static final g0 f(@qd.l g0.d dVar) {
        if ((dVar.Eb() & 2) != 0) {
            if (dVar instanceof g0) {
                return (g0) dVar;
            }
            if (dVar instanceof m) {
                g0.d dVarJc = ((m) dVar).jc();
                while (dVarJc != 0) {
                    if (dVarJc instanceof g0) {
                        return (g0) dVarJc;
                    }
                    dVarJc = (!(dVarJc instanceof m) || (dVarJc.Eb() & 2) == 0) ? dVarJc.zb() : ((m) dVarJc).jc();
                }
            }
        }
        return null;
    }

    public static final <T> void g(g0.d dVar, int i10, Function1<? super T, Unit> function1) {
        if (dVar == null) {
            return;
        }
        Intrinsics.P();
        throw null;
    }

    public static final <T> void h(g0.d dVar, int i10, boolean z10, Function1<? super T, Unit> function1) {
        if (dVar == null) {
            return;
        }
        Intrinsics.P();
        throw null;
    }

    public static final void i(@qd.l j jVar, long j10) {
        A(jVar).n0(j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c3, code lost:
    
        return null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.ui.layout.j j(@qd.l j jVar) {
        k1 k1VarD0;
        ?? r42;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (true) {
            if (l0VarZ == null) {
                break;
            }
            ?? Hb = dVarHb;
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 8388640) != 0) {
                while (Hb != 0) {
                    if ((Hb.Eb() & 8388640) != 0) {
                        if ((Hb.Eb() & 8388608) != 0) {
                            if (!(Hb instanceof androidx.compose.ui.layout.l)) {
                                if (Hb instanceof m) {
                                    g0.d dVarJc = ((m) Hb).jc();
                                    Hb = 0;
                                    while (dVarJc != null) {
                                        if (dVarJc instanceof androidx.compose.ui.layout.l) {
                                            Hb = dVarJc;
                                        }
                                        dVarJc = dVarJc.zb();
                                        Hb = Hb;
                                    }
                                } else {
                                    Hb = 0;
                                }
                            }
                            androidx.compose.ui.layout.l lVar = (androidx.compose.ui.layout.l) Hb;
                            if (lVar != null) {
                                return lVar.m5();
                            }
                        } else if ((Hb.Eb() & 32) == 0) {
                            continue;
                        } else {
                            if (Hb instanceof androidx.compose.ui.modifier.j) {
                                r42 = Hb;
                            } else if (Hb instanceof m) {
                                g0.d dVarJc2 = ((m) Hb).jc();
                                r42 = 0;
                                while (dVarJc2 != null) {
                                    if (dVarJc2 instanceof androidx.compose.ui.modifier.j) {
                                        r42 = dVarJc2;
                                    }
                                    dVarJc2 = dVarJc2.zb();
                                    r42 = r42;
                                }
                            } else {
                                r42 = 0;
                            }
                            androidx.compose.ui.modifier.j jVar2 = (androidx.compose.ui.modifier.j) r42;
                            if (jVar2 != null && jVar2.V1().a(androidx.compose.ui.layout.k.a())) {
                                return (androidx.compose.ui.layout.j) jVar2.V1().b(androidx.compose.ui.layout.k.a());
                            }
                        }
                    }
                    Hb = Hb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    private static final androidx.compose.runtime.collection.d<l0> k(l0 l0Var, boolean z10) {
        return z10 ? l0Var.R0() : l0Var.T0();
    }

    public static final boolean l(@qd.l j jVar, int i10) {
        return (jVar.z().yb() & i10) != 0;
    }

    public static final void m(@qd.l j jVar) {
        if (jVar.z().Lb()) {
            l0.b1(z(jVar), false, 1, null);
        }
    }

    public static final void n(@qd.l j jVar) {
        if (jVar.z().Lb()) {
            z(jVar).e1();
        }
    }

    public static final void o(@qd.l j jVar) throws Throwable {
        if (jVar.z().Lb()) {
            l0.k1(z(jVar), false, 1, null);
        }
    }

    public static final boolean p(@qd.l j jVar) {
        return jVar.z() == jVar;
    }

    @qd.m
    public static final g0.d q(@qd.l j jVar, int i10) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("nearestAncestor called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & i10) != 0) {
                        return dVarHb;
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    public static final <T> T r(j jVar, int i10) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        l0 l0VarZ = z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0.d s(androidx.compose.runtime.collection.d<g0.d> dVar) {
        if (dVar == null || dVar.J() == 0) {
            return null;
        }
        return (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
    }

    public static final void t(@qd.l j jVar) {
        z(jVar).R1();
    }

    @qd.l
    public static final m1 u(@qd.l j jVar, int i10) {
        m1 m1VarAb = jVar.z().Ab();
        Intrinsics.m(m1VarAb);
        if (m1VarAb.q6() != jVar || !p1.j(i10)) {
            return m1VarAb;
        }
        m1 m1VarV6 = m1VarAb.v6();
        Intrinsics.m(m1VarV6);
        return m1VarV6;
    }

    @qd.l
    public static final androidx.compose.ui.unit.e v(@qd.l j jVar) {
        return z(jVar).a();
    }

    @qd.l
    public static final f3 w(@qd.l j jVar) {
        return A(jVar).q0();
    }

    @qd.l
    public static final androidx.compose.ui.layout.j0 x(@qd.l j jVar) {
        if (!jVar.z().Lb()) {
            u0.a.i("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        androidx.compose.ui.layout.j0 j0VarX = u(jVar, 2).X();
        if (!j0VarX.z()) {
            u0.a.i("LayoutCoordinates is not attached.");
        }
        return j0VarX;
    }

    @qd.l
    public static final androidx.compose.ui.unit.x y(@qd.l j jVar) {
        return z(jVar).getLayoutDirection();
    }

    @qd.l
    public static final l0 z(@qd.l j jVar) {
        m1 m1VarAb = jVar.z().Ab();
        if (m1VarAb != null) {
            return m1VarAb.C5();
        }
        throw androidx.compose.ui.autofill.a.a("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }
}