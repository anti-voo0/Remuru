package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.g8;
import androidx.compose.runtime.t8;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import o0.g;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J3\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J<\u0010'\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\"\u0010&\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0$\u0012\u0006\u0012\u0004\u0018\u00010%0#H\u0096@¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\b/\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010=\u001a\b\u0012\u0004\u0012\u00020\f098\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010<R(\u0010D\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b-\u0010>\u0012\u0004\bC\u0010\u000e\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010F\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010JR\u001a\u0010P\u001a\u00020L8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010M\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010@¨\u0006S"}, d2 = {"Landroidx/compose/foundation/f;", "Landroidx/compose/foundation/f5;", "Landroid/content/Context;", "context", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/h2;", "glowColor", "Landroidx/compose/foundation/layout/g8;", "glowDrawPadding", "<init>", "(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "d", "()V", "Lo0/g;", "delta", "", "n", "(J)Z", "scroll", "", "m", "(J)F", "j", "k", "l", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "Lkotlin/Function1;", "performScroll", "C", "(JILkotlin/jvm/functions/Function1;)J", "Landroidx/compose/ui/unit/d0;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "D", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lo0/n;", "size", "p", "(J)V", "e", "()J", "i", "a", "Landroidx/compose/ui/unit/e;", "b", "J", "pointerPosition", "Landroidx/compose/foundation/q2;", "c", "Landroidx/compose/foundation/q2;", "edgeEffectWrapper", "Landroidx/compose/runtime/e5;", "Landroidx/compose/runtime/e5;", "h", "()Landroidx/compose/runtime/e5;", "redrawSignal", "Z", "f", "()Z", "o", "(Z)V", "g", "invalidationEnabled", "scrollCycleInProgress", "containerSize", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Landroidx/compose/ui/input/pointer/c1;", "Landroidx/compose/ui/input/pointer/c1;", "pointerInputNode", "Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/node/j;", "z", "()Landroidx/compose/ui/node/j;", "node", "A", "isInProgress", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 AndroidOverscroll.android.kt\nandroidx/compose/foundation/EdgeEffectWrapper\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,1078:1\n69#2:1079\n69#2:1082\n69#2:1085\n69#2:1088\n69#2:1091\n65#2:1094\n65#2:1097\n65#2:1100\n65#2:1103\n65#2:1106\n65#2:1113\n69#2:1116\n65#2:1118\n69#2:1121\n65#2:1123\n65#2:1126\n69#2:1129\n69#2:1132\n65#2:1160\n69#2:1164\n65#2:1177\n65#2:1180\n65#2:1183\n65#2:1186\n69#2:1189\n69#2:1192\n69#2:1195\n69#2:1198\n65#2:1201\n69#2:1204\n69#2:1211\n65#2:1214\n69#2:1217\n69#2:1224\n69#2:1227\n65#2:1230\n65#2:1237\n69#2:1240\n65#2:1243\n65#2:1250\n70#3:1080\n70#3:1083\n70#3:1086\n70#3:1089\n70#3:1092\n60#3:1095\n60#3:1098\n60#3:1101\n60#3:1104\n60#3:1107\n53#3,3:1110\n60#3:1114\n70#3:1117\n60#3:1119\n70#3:1122\n60#3:1124\n60#3:1127\n70#3:1130\n70#3:1133\n60#3:1136\n60#3:1139\n70#3:1142\n70#3:1145\n60#3:1153\n70#3:1156\n80#3:1158\n60#3:1161\n70#3:1165\n53#3,3:1169\n60#3:1178\n60#3:1181\n60#3:1184\n60#3:1187\n70#3:1190\n70#3:1193\n70#3:1196\n70#3:1199\n60#3:1202\n70#3:1205\n70#3:1209\n70#3:1212\n60#3:1215\n70#3:1218\n70#3:1222\n70#3:1225\n70#3:1228\n60#3:1231\n60#3:1235\n60#3:1238\n70#3:1241\n60#3:1244\n60#3:1248\n60#3:1251\n23#4:1081\n23#4:1084\n23#4:1087\n23#4:1090\n23#4:1093\n23#4:1096\n23#4:1099\n23#4:1102\n23#4:1105\n23#4:1108\n23#4:1115\n23#4:1120\n23#4:1125\n23#4:1128\n23#4:1131\n23#4:1134\n23#4:1137\n23#4:1140\n23#4:1143\n23#4:1146\n23#4:1154\n23#4:1162\n23#4:1166\n23#4:1179\n23#4:1182\n23#4:1185\n23#4:1188\n23#4:1191\n23#4:1194\n23#4:1197\n23#4:1200\n23#4:1203\n23#4:1206\n23#4:1210\n23#4:1213\n23#4:1216\n23#4:1219\n23#4:1223\n23#4:1226\n23#4:1229\n23#4:1232\n23#4:1236\n23#4:1239\n23#4:1242\n23#4:1245\n23#4:1249\n23#4:1252\n30#5:1109\n273#5:1159\n30#5:1168\n57#6:1135\n57#6:1138\n61#6:1141\n61#6:1144\n57#6:1152\n61#6:1155\n57#6:1163\n61#6:1167\n61#6:1207\n61#6:1208\n61#6:1220\n61#6:1221\n57#6:1233\n57#6:1234\n57#6:1246\n57#6:1247\n953#7,5:1147\n953#7,5:1172\n30#8:1157\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect\n*L\n567#1:1079\n568#1:1082\n577#1:1085\n579#1:1088\n588#1:1091\n594#1:1094\n595#1:1097\n604#1:1100\n606#1:1103\n615#1:1106\n633#1:1113\n633#1:1116\n634#1:1118\n634#1:1121\n653#1:1123\n656#1:1126\n663#1:1129\n666#1:1132\n781#1:1160\n782#1:1164\n855#1:1177\n856#1:1180\n859#1:1183\n860#1:1186\n863#1:1189\n864#1:1192\n867#1:1195\n868#1:1198\n875#1:1201\n876#1:1204\n882#1:1211\n889#1:1214\n890#1:1217\n897#1:1224\n904#1:1227\n905#1:1230\n912#1:1237\n919#1:1240\n920#1:1243\n927#1:1250\n567#1:1080\n568#1:1083\n577#1:1086\n579#1:1089\n588#1:1092\n594#1:1095\n595#1:1098\n604#1:1101\n606#1:1104\n615#1:1107\n619#1:1110,3\n633#1:1114\n633#1:1117\n634#1:1119\n634#1:1122\n653#1:1124\n656#1:1127\n663#1:1130\n666#1:1133\n701#1:1136\n705#1:1139\n713#1:1142\n717#1:1145\n769#1:1153\n769#1:1156\n769#1:1158\n781#1:1161\n782#1:1165\n783#1:1169,3\n855#1:1178\n856#1:1181\n859#1:1184\n860#1:1187\n863#1:1190\n864#1:1193\n867#1:1196\n868#1:1199\n875#1:1202\n876#1:1205\n878#1:1209\n882#1:1212\n889#1:1215\n890#1:1218\n893#1:1222\n897#1:1225\n904#1:1228\n905#1:1231\n908#1:1235\n912#1:1238\n919#1:1241\n920#1:1244\n923#1:1248\n927#1:1251\n567#1:1081\n568#1:1084\n577#1:1087\n579#1:1090\n588#1:1093\n594#1:1096\n595#1:1099\n604#1:1102\n606#1:1105\n615#1:1108\n633#1:1115\n634#1:1120\n653#1:1125\n656#1:1128\n663#1:1131\n666#1:1134\n701#1:1137\n705#1:1140\n713#1:1143\n717#1:1146\n769#1:1154\n781#1:1162\n782#1:1166\n855#1:1179\n856#1:1182\n859#1:1185\n860#1:1188\n863#1:1191\n864#1:1194\n867#1:1197\n868#1:1200\n875#1:1203\n876#1:1206\n878#1:1210\n882#1:1213\n889#1:1216\n890#1:1219\n893#1:1223\n897#1:1226\n904#1:1229\n905#1:1232\n908#1:1236\n912#1:1239\n919#1:1242\n920#1:1245\n923#1:1249\n927#1:1252\n619#1:1109\n780#1:1159\n783#1:1168\n701#1:1135\n705#1:1138\n713#1:1141\n717#1:1144\n769#1:1152\n769#1:1155\n781#1:1163\n782#1:1167\n876#1:1207\n878#1:1208\n890#1:1220\n893#1:1221\n905#1:1233\n908#1:1234\n920#1:1246\n923#1:1247\n760#1:1147,5\n839#1:1172,5\n769#1:1157\n*E\n"})
public final class f implements f5 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f8172k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f8173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q2 f8175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<Unit> f8176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f8179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f8180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.pointer.c1 f8181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.j f8182j;

    /* JADX INFO: compiled from: AndroidOverscroll.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", f = "AndroidOverscroll.android.kt", i = {1}, l = {693, 725}, m = "applyToFling-BMRW4eQ", n = {"remainingVelocity"}, s = {"J$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8184b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8186d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8184b = obj;
            this.f8186d |= Integer.MIN_VALUE;
            return f.this.D(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: AndroidOverscroll.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: AndroidOverscroll.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1", f = "AndroidOverscroll.android.kt", i = {0, 1}, l = {788, 792}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1078:1\n231#2,2:1079\n35#2,5:1081\n233#2:1086\n118#2:1087\n35#2,5:1088\n119#2:1093\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect$pointerInputNode$1$1\n*L\n792#1:1079,2\n792#1:1081,5\n792#1:1086\n796#1:1087\n796#1:1088,5\n796#1:1093\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f8188b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f8189c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f f8190d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8190d = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8190d, continuation);
                aVar.f8189c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
            
                if (r15 != r0) goto L18;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005c -> B:18:0x005f). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                androidx.compose.ui.input.pointer.c cVar;
                Object obj2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8188b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f8189c;
                    this.f8189c = cVar2;
                    this.f8188b = 1;
                    aVar = this;
                    obj = androidx.compose.foundation.gestures.j5.f(cVar2, false, null, aVar, 2, null);
                    if (obj != coroutineSingletons) {
                        cVar = cVar2;
                    }
                    return coroutineSingletons;
                }
                if (i10 == 1) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f8189c;
                    ResultKt.n(obj);
                    aVar = this;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cVar = (androidx.compose.ui.input.pointer.c) this.f8189c;
                    ResultKt.n(obj);
                    aVar = this;
                    List<androidx.compose.ui.input.pointer.f0> listE = ((androidx.compose.ui.input.pointer.s) obj).e();
                    ArrayList arrayList = new ArrayList(listE.size());
                    int size = listE.size();
                    int i11 = 0;
                    for (int i12 = 0; i12 < size; i12++) {
                        androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i12);
                        if (f0Var.z()) {
                            arrayList.add(f0Var);
                        }
                    }
                    f fVar = aVar.f8190d;
                    int size2 = arrayList.size();
                    while (true) {
                        if (i11 >= size2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i11);
                        if (androidx.compose.ui.input.pointer.e0.d(((androidx.compose.ui.input.pointer.f0) obj2).u(), fVar.f8180h)) {
                            break;
                        }
                        i11++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) obj2;
                    if (f0Var2 == null) {
                        f0Var2 = (androidx.compose.ui.input.pointer.f0) CollectionsKt.L2(arrayList);
                    }
                    if (f0Var2 != null) {
                        aVar.f8190d.f8180h = f0Var2.u();
                        aVar.f8190d.f8174b = f0Var2.x();
                    }
                    if (arrayList.isEmpty()) {
                        aVar.f8190d.f8180h = -1L;
                        return Unit.f107790a;
                    }
                    aVar.f8189c = cVar;
                    aVar.f8188b = 2;
                    obj = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
                }
                androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) obj;
                aVar.f8190d.f8180h = f0Var3.u();
                aVar.f8190d.f8174b = f0Var3.x();
                aVar.f8189c = cVar;
                aVar.f8188b = 2;
                obj = androidx.compose.ui.input.pointer.c.x1(cVar, null, this, 1, null);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new a(f.this, null), continuation);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
        }
    }

    public /* synthetic */ f(Context context, androidx.compose.ui.unit.e eVar, long j10, g8 g8Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, j10, g8Var);
    }

    private final void d() {
        boolean z10;
        q2 q2Var = this.f8175c;
        EdgeEffect edgeEffect = q2Var.f12689d;
        boolean z11 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z10 = !edgeEffect.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = q2Var.f12690e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z10 = !edgeEffect2.isFinished() || z10;
        }
        EdgeEffect edgeEffect3 = q2Var.f12691f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z10 = !edgeEffect3.isFinished() || z10;
        }
        EdgeEffect edgeEffect4 = q2Var.f12692g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z10) {
                z11 = false;
            }
            z10 = z11;
        }
        if (z10) {
            i();
        }
    }

    @androidx.annotation.m1
    public static /* synthetic */ void g() {
    }

    private final float j(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f8179g & 4294967295L));
        EdgeEffect edgeEffectH = this.f8175c.h();
        o2 o2Var = o2.f12287a;
        return o2Var.c(edgeEffectH) == 0.0f ? Float.intBitsToFloat((int) (this.f8179g & 4294967295L)) * (-o2Var.e(edgeEffectH, -fIntBitsToFloat2, 1 - fIntBitsToFloat)) : Float.intBitsToFloat(i10);
    }

    private final float k(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f8179g >> 32));
        EdgeEffect edgeEffectJ = this.f8175c.j();
        o2 o2Var = o2.f12287a;
        return o2Var.c(edgeEffectJ) == 0.0f ? Float.intBitsToFloat((int) (this.f8179g >> 32)) * o2Var.e(edgeEffectJ, fIntBitsToFloat2, 1 - fIntBitsToFloat) : Float.intBitsToFloat(i10);
    }

    private final float l(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f8179g >> 32));
        EdgeEffect edgeEffectL = this.f8175c.l();
        o2 o2Var = o2.f12287a;
        return o2Var.c(edgeEffectL) == 0.0f ? Float.intBitsToFloat((int) (this.f8179g >> 32)) * (-o2Var.e(edgeEffectL, -fIntBitsToFloat2, fIntBitsToFloat)) : Float.intBitsToFloat(i10);
    }

    private final float m(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (e() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f8179g & 4294967295L));
        EdgeEffect edgeEffectN = this.f8175c.n();
        o2 o2Var = o2.f12287a;
        return o2Var.c(edgeEffectN) == 0.0f ? Float.intBitsToFloat((int) (this.f8179g & 4294967295L)) * o2Var.e(edgeEffectN, fIntBitsToFloat2, fIntBitsToFloat) : Float.intBitsToFloat(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean n(long j10) {
        boolean zT;
        if (this.f8175c.t()) {
            int i10 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i10) < 0.0f) {
                o2.f12287a.f(this.f8175c.j(), Float.intBitsToFloat(i10));
                zT = this.f8175c.t();
            } else {
                zT = false;
            }
        }
        if (this.f8175c.w()) {
            int i11 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i11) > 0.0f) {
                o2.f12287a.f(this.f8175c.l(), Float.intBitsToFloat(i11));
                zT = zT || this.f8175c.w();
            }
        }
        if (this.f8175c.A()) {
            int i12 = (int) (j10 & 4294967295L);
            if (Float.intBitsToFloat(i12) < 0.0f) {
                o2.f12287a.f(this.f8175c.n(), Float.intBitsToFloat(i12));
                zT = zT || this.f8175c.A();
            }
        }
        if (this.f8175c.q()) {
            int i13 = (int) (j10 & 4294967295L);
            if (Float.intBitsToFloat(i13) > 0.0f) {
                o2.f12287a.f(this.f8175c.h(), Float.intBitsToFloat(i13));
                return zT || this.f8175c.q();
            }
        }
        return zT;
    }

    @Override // androidx.compose.foundation.f5
    public boolean A() {
        q2 q2Var = this.f8175c;
        EdgeEffect edgeEffect = q2Var.f12689d;
        if (edgeEffect != null && o2.f12287a.c(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = q2Var.f12690e;
        if (edgeEffect2 != null && o2.f12287a.c(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = q2Var.f12691f;
        if (edgeEffect3 != null && o2.f12287a.c(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = q2Var.f12692g;
        return (edgeEffect4 == null || o2.f12287a.c(edgeEffect4) == 0.0f) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4 A[PHI: r11
      0x00c4: PHI (r11v9 float) = (r11v8 float), (r11v12 float) binds: [B:43:0x00f5, B:32:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e A[PHI: r14
      0x013e: PHI (r14v9 float) = (r14v8 float), (r14v12 float) binds: [B:67:0x016e, B:56:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.foundation.f5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long C(long j10, int i10, @qd.l Function1<? super o0.g, o0.g> function1) {
        float fJ;
        float fIntBitsToFloat;
        float fL;
        float fIntBitsToFloat2;
        long j11;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        if (o0.n.v(this.f8179g)) {
            return function1.invoke(o0.g.d(j10)).B();
        }
        if (!this.f8178f) {
            if (this.f8175c.v()) {
                o0.g.f114490b.getClass();
                k(o0.g.f114491c);
            }
            if (this.f8175c.y()) {
                o0.g.f114490b.getClass();
                l(o0.g.f114491c);
            }
            if (this.f8175c.C()) {
                o0.g.f114490b.getClass();
                m(o0.g.f114491c);
            }
            if (this.f8175c.s()) {
                o0.g.f114490b.getClass();
                j(o0.g.f114491c);
            }
            this.f8178f = true;
        }
        float fE = v.e(i10);
        long jY = o0.g.y(j10, fE);
        int i12 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i12) != 0.0f) {
            if (this.f8175c.C() && Float.intBitsToFloat(i12) < 0.0f) {
                fJ = m(jY);
                if (!this.f8175c.C()) {
                    this.f8175c.n().finish();
                }
                if (fJ == Float.intBitsToFloat((int) (jY & 4294967295L))) {
                    fIntBitsToFloat = Float.intBitsToFloat(i12);
                }
            } else if (!this.f8175c.s() || Float.intBitsToFloat(i12) <= 0.0f) {
                fIntBitsToFloat = 0.0f;
            } else {
                fJ = j(jY);
                if (!this.f8175c.s()) {
                    this.f8175c.h().finish();
                }
                fIntBitsToFloat = fJ == Float.intBitsToFloat((int) (jY & 4294967295L)) ? Float.intBitsToFloat(i12) : fJ / fE;
            }
        }
        int i13 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i13) != 0.0f) {
            if (this.f8175c.v() && Float.intBitsToFloat(i13) < 0.0f) {
                fL = k(jY);
                if (!this.f8175c.v()) {
                    this.f8175c.j().finish();
                }
                if (fL == Float.intBitsToFloat((int) (jY >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i13);
                }
            } else if (!this.f8175c.y() || Float.intBitsToFloat(i13) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fL = l(jY);
                if (!this.f8175c.y()) {
                    this.f8175c.l().finish();
                }
                fIntBitsToFloat2 = fL == Float.intBitsToFloat((int) (jY >> 32)) ? Float.intBitsToFloat(i13) : fL / fE;
            }
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        if (!o0.g.l(jFloatToRawIntBits, o0.g.f114491c)) {
            i();
        }
        long jV = o0.g.v(j10, jFloatToRawIntBits);
        long jB = function1.invoke(o0.g.d(jV)).B();
        long jV2 = o0.g.v(jV, jB);
        if ((Float.intBitsToFloat((int) (jV >> 32)) != 0.0f || Float.intBitsToFloat((int) (jV & 4294967295L)) != 0.0f) && (Float.intBitsToFloat((int) (jB >> 32)) != 0.0f || Float.intBitsToFloat((int) (jB & 4294967295L)) != 0.0f)) {
            q2 q2Var = this.f8175c;
            if (q2Var.v() || q2Var.C() || q2Var.y() || q2Var.s()) {
                d();
            }
        }
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
            int i14 = (int) (jV2 >> 32);
            if (Float.intBitsToFloat(i14) > 0.5f) {
                k(jV2);
            } else {
                if (Float.intBitsToFloat(i14) >= -0.5f) {
                    j11 = jFloatToRawIntBits;
                    z11 = false;
                    i11 = (int) (jV2 & 4294967295L);
                    if (Float.intBitsToFloat(i11) <= 0.5f) {
                        m(jV2);
                    } else {
                        if (Float.intBitsToFloat(i11) >= -0.5f) {
                            z12 = false;
                            z10 = !z11 || z12;
                            aVar.getClass();
                            if (!o0.g.l(jV, o0.g.f114491c)) {
                                z10 = n(j10) || z10;
                            }
                            if (z10) {
                                i();
                            }
                            return o0.g.w(j11, jB);
                        }
                        j(jV2);
                    }
                    z12 = true;
                    if (z11) {
                    }
                    aVar.getClass();
                    if (!o0.g.l(jV, o0.g.f114491c)) {
                    }
                    if (z10) {
                    }
                    return o0.g.w(j11, jB);
                }
                l(jV2);
            }
            z11 = true;
            j11 = jFloatToRawIntBits;
            i11 = (int) (jV2 & 4294967295L);
            if (Float.intBitsToFloat(i11) <= 0.5f) {
            }
            z12 = true;
            if (z11) {
            }
            aVar.getClass();
            if (!o0.g.l(jV, o0.g.f114491c)) {
            }
            if (z10) {
            }
            return o0.g.w(j11, jB);
        }
        j11 = jFloatToRawIntBits;
        aVar.getClass();
        if (!o0.g.l(jV, o0.g.f114491c)) {
        }
        if (z10) {
        }
        return o0.g.w(j11, jB);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r14.invoke(r12, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0135, code lost:
    
        if (r15 == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.f5
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object D(long j10, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super androidx.compose.ui.unit.d0>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        long jP;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f8186d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8186d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objInvoke = aVar.f8184b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f8186d;
        if (i11 == 0) {
            ResultKt.n(objInvoke);
            if (o0.n.v(this.f8179g)) {
                androidx.compose.ui.unit.d0 d0VarB = androidx.compose.ui.unit.d0.b(j10);
                aVar.f8186d = 1;
            } else {
                long jA = androidx.compose.ui.unit.e0.a((!this.f8175c.v() || androidx.compose.ui.unit.d0.l(j10) >= 0.0f) ? (!this.f8175c.y() || androidx.compose.ui.unit.d0.l(j10) <= 0.0f) ? 0.0f : -o2.f12287a.a(this.f8175c.l(), -androidx.compose.ui.unit.d0.l(j10), Float.intBitsToFloat((int) (this.f8179g >> 32)), this.f8173a) : o2.f12287a.a(this.f8175c.j(), androidx.compose.ui.unit.d0.l(j10), Float.intBitsToFloat((int) (this.f8179g >> 32)), this.f8173a), (!this.f8175c.C() || androidx.compose.ui.unit.d0.n(j10) >= 0.0f) ? (!this.f8175c.s() || androidx.compose.ui.unit.d0.n(j10) <= 0.0f) ? 0.0f : -o2.f12287a.a(this.f8175c.h(), -androidx.compose.ui.unit.d0.n(j10), Float.intBitsToFloat((int) (4294967295L & this.f8179g)), this.f8173a) : o2.f12287a.a(this.f8175c.n(), androidx.compose.ui.unit.d0.n(j10), Float.intBitsToFloat((int) (4294967295L & this.f8179g)), this.f8173a));
                androidx.compose.ui.unit.d0.f37227b.getClass();
                if (!androidx.compose.ui.unit.d0.j(jA, androidx.compose.ui.unit.d0.f37228c)) {
                    i();
                }
                jP = androidx.compose.ui.unit.d0.p(j10, jA);
                androidx.compose.ui.unit.d0 d0VarB2 = androidx.compose.ui.unit.d0.b(jP);
                aVar.f8183a = jP;
                aVar.f8186d = 2;
                objInvoke = function2.invoke(d0VarB2, aVar);
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            ResultKt.n(objInvoke);
            return Unit.f107790a;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jP = aVar.f8183a;
        ResultKt.n(objInvoke);
        long jP2 = androidx.compose.ui.unit.d0.p(jP, ((androidx.compose.ui.unit.d0) objInvoke).v());
        this.f8178f = false;
        if (androidx.compose.ui.unit.d0.l(jP2) > 0.0f) {
            o2.f12287a.d(this.f8175c.j(), MathKt.L0(androidx.compose.ui.unit.d0.l(jP2)));
        } else if (androidx.compose.ui.unit.d0.l(jP2) < 0.0f) {
            o2.f12287a.d(this.f8175c.l(), -MathKt.L0(androidx.compose.ui.unit.d0.l(jP2)));
        }
        if (androidx.compose.ui.unit.d0.n(jP2) > 0.0f) {
            o2.f12287a.d(this.f8175c.n(), MathKt.L0(androidx.compose.ui.unit.d0.n(jP2)));
        } else if (androidx.compose.ui.unit.d0.n(jP2) < 0.0f) {
            o2.f12287a.d(this.f8175c.h(), -MathKt.L0(androidx.compose.ui.unit.d0.n(jP2)));
        }
        d();
        return Unit.f107790a;
    }

    public final long e() {
        long jB = this.f8174b;
        if ((9223372034707292159L & jB) == o0.d.f114479d) {
            jB = o0.o.b(this.f8179g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32)) / Float.intBitsToFloat((int) (this.f8179g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jB & 4294967295L)) / Float.intBitsToFloat((int) (this.f8179g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final boolean f() {
        return this.f8177e;
    }

    @qd.l
    public final androidx.compose.runtime.e5<Unit> h() {
        return this.f8176d;
    }

    public final void i() {
        if (this.f8177e) {
            this.f8176d.setValue(Unit.f107790a);
        }
    }

    public final void o(boolean z10) {
        this.f8177e = z10;
    }

    public final void p(long j10) {
        long j11 = this.f8179g;
        o0.n.f114514b.getClass();
        boolean zK = o0.n.k(j11, o0.n.f114515c);
        boolean zK2 = o0.n.k(j10, this.f8179g);
        this.f8179g = j10;
        if (!zK2) {
            q2 q2Var = this.f8175c;
            int iL0 = MathKt.L0(Float.intBitsToFloat((int) (j10 >> 32)));
            q2Var.D((((long) MathKt.L0(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iL0) << 32));
        }
        if (zK || zK2) {
            return;
        }
        d();
    }

    @Override // androidx.compose.foundation.f5
    @qd.l
    public androidx.compose.ui.node.j z() {
        return this.f8182j;
    }

    private f(Context context, androidx.compose.ui.unit.e eVar, long j10, g8 g8Var) {
        this.f8173a = eVar;
        o0.g.f114490b.getClass();
        this.f8174b = o0.g.f114493e;
        q2 q2Var = new q2(context, androidx.compose.ui.graphics.j2.t(j10));
        this.f8175c = q2Var;
        this.f8176d = t8.k(Unit.f107790a, t8.o());
        this.f8177e = true;
        o0.n.f114514b.getClass();
        this.f8179g = o0.n.f114515c;
        this.f8180h = -1L;
        androidx.compose.ui.input.pointer.c1 c1VarA = androidx.compose.ui.input.pointer.a1.a(new b());
        this.f8181i = c1VarA;
        this.f8182j = Build.VERSION.SDK_INT >= 31 ? new x6(c1VarA, this, q2Var) : new n3(c1VarA, this, q2Var, g8Var);
    }
}