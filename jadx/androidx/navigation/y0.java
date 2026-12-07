package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.navigation.a2;
import androidx.navigation.t3;
import androidx.navigation.y0;
import androidx.navigation.y2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: NavController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 T2\u00020\u0001:\u0006½\u0001¹\u0001´\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ5\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00140\u00122\u0006\u0010\u0016\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0003¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u00060)R\u00020\u00002\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0'H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\"2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\bH\u0017¢\u0006\u0004\b1\u0010\u000eJ!\u00102\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b2\u00103J)\u00104\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0017¢\u0006\u0004\b4\u0010\fJ)\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b6\u00107J.\u00109\u001a\u00020\b\"\n\b\u0000\u00108\u0018\u0001*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0087\b¢\u0006\u0004\b9\u0010:J9\u0010<\u001a\u00020\b\"\b\b\u0000\u00108*\u00020\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000;2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b<\u0010=J3\u0010>\u001a\u00020\b\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0019H\u0007¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\bB\u0010CJ\u001c\u0010D\u001a\u00020\b\"\n\b\u0000\u00108\u0018\u0001*\u00020\u0001H\u0087\b¢\u0006\u0004\bD\u0010\u000eJ'\u0010E\u001a\u00020\b\"\b\b\u0000\u00108*\u00020\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000;H\u0007¢\u0006\u0004\bE\u0010FJ!\u0010G\u001a\u00020\b\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u0000H\u0007¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\bH\u0017¢\u0006\u0004\bI\u0010\u000eJ\u0019\u0010K\u001a\u00020\"2\b\b\u0001\u0010J\u001a\u00020\u0006H\u0017¢\u0006\u0004\bK\u0010LJ)\u0010N\u001a\u00020\"2\b\b\u0001\u0010J\u001a\u00020\u00062\u000e\u0010M\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bN\u0010OJ'\u0010R\u001a\u00020\"2\u0006\u0010Q\u001a\u00020P2\u000e\u0010M\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\bH\u0000¢\u0006\u0004\bT\u0010\u000eJ\u0019\u00108\u001a\u00020\b2\b\u0010V\u001a\u0004\u0018\u00010UH\u0017¢\u0006\u0004\b8\u0010WJ\u0017\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020XH\u0007¢\u0006\u0004\bZ\u0010[J'\u0010]\u001a\u0004\u0018\u00010\u001c2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b]\u0010^J3\u0010`\u001a\u0004\u0018\u00010\u001c*\u00020\u001c2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010_\u001a\u00020\b2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b`\u0010aJ\u0019\u0010b\u001a\u0004\u0018\u00010\u001c2\u0006\u00105\u001a\u00020\u0019H\u0007¢\u0006\u0004\bb\u0010cJ\u0019\u0010e\u001a\u00020\"2\b\b\u0001\u0010d\u001a\u00020\u0006H\u0017¢\u0006\u0004\be\u0010LJ)\u0010f\u001a\u00020\"2\b\b\u0001\u0010d\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0004\bf\u0010OJ3\u0010g\u001a\u00020\"2\b\b\u0001\u0010d\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bg\u0010hJ=\u0010i\u001a\u00020\"2\b\b\u0001\u0010d\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020kH\u0017¢\u0006\u0004\bl\u0010mJ!\u0010n\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020k2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bn\u0010oJ+\u0010p\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020k2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\"2\u0006\u0010Y\u001a\u00020XH\u0017¢\u0006\u0004\br\u0010sJ!\u0010t\u001a\u00020\"2\u0006\u0010Y\u001a\u00020X2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bt\u0010uJ+\u0010v\u001a\u00020\"2\u0006\u0010Y\u001a\u00020X2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0017¢\u0006\u0004\bv\u0010wJ#\u0010x\u001a\u00020\"2\u0006\u0010Y\u001a\u00020X2\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014H\u0000¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020\"2\u0006\u0010{\u001a\u00020zH\u0017¢\u0006\u0004\b|\u0010}J!\u0010~\u001a\u00020\"2\u0006\u0010{\u001a\u00020z2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b~\u0010\u007fJ\"\u0010\u0080\u0001\u001a\u00020\"2\u0006\u0010{\u001a\u00020z2\u0006\u0010!\u001a\u00020 H\u0017¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J7\u0010\u0086\u0001\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00192\u001b\u0010\u0085\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\"0\u0082\u0001¢\u0006\u0003\b\u0084\u0001H\u0007¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J2\u0010\u0088\u0001\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001JA\u0010\u008a\u0001\u001a\u00020\"\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u00002\u001b\u0010\u0085\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020\"0\u0082\u0001¢\u0006\u0003\b\u0084\u0001H\u0007¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J<\u0010\u008c\u0001\u001a\u00020\"\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0013\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0091\u0001\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J#\u0010\u0094\u0001\u001a\u00020\"2\u000f\u0010\u0093\u0001\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014H\u0017¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001c\u0010\u0098\u0001\u001a\u00020\"2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0017¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009c\u0001\u001a\u00020\"2\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001H\u0017¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001b\u0010\u009f\u0001\u001a\u00020\"2\u0007\u0010\u009e\u0001\u001a\u00020\bH\u0017¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001c\u0010£\u0001\u001a\u00020\"2\b\u0010¢\u0001\u001a\u00030¡\u0001H\u0017¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001e\u0010§\u0001\u001a\u00030¦\u00012\t\b\u0001\u0010¥\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001d\u0010ª\u0001\u001a\u00030©\u00012\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0019\u0010¬\u0001\u001a\u00030©\u00012\u0006\u00105\u001a\u00020\u0019¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J \u0010®\u0001\u001a\u00030©\u0001\"\n\b\u0000\u00108\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0006\b®\u0001\u0010¯\u0001J)\u0010°\u0001\u001a\u00030©\u0001\"\b\b\u0000\u00108*\u00020\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000;¢\u0006\u0006\b°\u0001\u0010±\u0001J#\u0010²\u0001\u001a\u00030©\u0001\"\b\b\u0000\u00108*\u00020\u00012\u0006\u00105\u001a\u00028\u0000¢\u0006\u0006\b²\u0001\u0010³\u0001R\u001b\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010»\u0001\u001a\u00030¸\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R \u0010Á\u0001\u001a\u00030¼\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001c\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R(\u0010Î\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0005\bÌ\u0001\u0010\u000e\"\u0006\bÍ\u0001\u0010 \u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0019\u0010×\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ë\u0001R \u0010Û\u0001\u001a\u00030Æ\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b.\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001R\u0017\u0010Þ\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\b\u001a\u0006\bÜ\u0001\u0010Ý\u0001R(\u0010Q\u001a\u00020P2\u0006\u0010Q\u001a\u00020P8W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R#\u0010ç\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030©\u00010ä\u00010ã\u00018G¢\u0006\b\u001a\u0006\bå\u0001\u0010æ\u0001R#\u0010é\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030©\u00010ä\u00010ã\u00018F¢\u0006\b\u001a\u0006\bè\u0001\u0010æ\u0001R,\u0010ð\u0001\u001a\u00030ê\u00012\b\u0010ë\u0001\u001a\u00030ê\u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010ó\u0001\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\b\u001a\u0006\bñ\u0001\u0010ò\u0001R\u001a\u0010õ\u0001\u001a\u0005\u0018\u00010©\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bô\u0001\u0010¯\u0001R\u001c\u0010ù\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010ö\u00018F¢\u0006\b\u001a\u0006\b÷\u0001\u0010ø\u0001R\u001a\u0010û\u0001\u001a\u0005\u0018\u00010©\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010¯\u0001¨\u0006ü\u0001"}, d2 = {"Landroidx/navigation/y0;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "destinationId", "", "inclusive", "saveState", "P0", "(IZZ)Z", "d1", "()Z", "e1", "", "deepLink", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "newTask", "V", "([I[Landroid/os/Bundle;Z)Z", "", "z", "([I)Ljava/lang/String;", "Landroidx/navigation/a2;", "node", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "", "l0", "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "f1", "()V", "Landroidx/navigation/t3;", "navigator", "Landroidx/navigation/y0$b;", "r", "(Landroidx/navigation/t3;)Landroidx/navigation/y0$b;", "Landroidx/navigation/y0$c;", "listener", "j", "(Landroidx/navigation/y0$c;)V", "R0", "A0", "B0", "(IZ)Z", "C0", "route", "G0", "(Ljava/lang/String;ZZ)Z", "T", "K0", "(ZZ)Z", "Lkotlin/reflect/KClass;", "I0", "(Lkotlin/reflect/KClass;ZZ)Z", "E0", "(Ljava/lang/Object;ZZ)Z", "o", "(Ljava/lang/String;)Z", "m", "(I)Z", "l", "p", "(Lkotlin/reflect/KClass;)Z", "n", "(Ljava/lang/Object;)Z", "z0", "graphResId", "V0", "(I)V", "startDestinationArgs", "W0", "(ILandroid/os/Bundle;)V", "Landroidx/navigation/g2;", "graph", "Y0", "(Landroidx/navigation/g2;Landroid/os/Bundle;)V", "k", "Landroid/content/Intent;", "intent", "(Landroid/content/Intent;)Z", "Landroidx/navigation/y1;", "request", "U", "(Landroidx/navigation/y1;)Z", "matchingDest", "u", "(ILandroidx/navigation/a2;)Landroidx/navigation/a2;", "searchChildren", "x", "(Landroidx/navigation/a2;IZLandroidx/navigation/a2;)Landroidx/navigation/a2;", "v", "(Ljava/lang/String;)Landroidx/navigation/a2;", "resId", "b0", "c0", "d0", "(ILandroid/os/Bundle;Landroidx/navigation/y2;)V", "e0", "(ILandroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "Landroid/net/Uri;", "f0", "(Landroid/net/Uri;)V", "g0", "(Landroid/net/Uri;Landroidx/navigation/y2;)V", "h0", "(Landroid/net/Uri;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "i0", "(Landroidx/navigation/y1;)V", "j0", "(Landroidx/navigation/y1;Landroidx/navigation/y2;)V", "k0", "(Landroidx/navigation/y1;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "g1", "(Landroidx/navigation/y1;Landroid/os/Bundle;)V", "Landroidx/navigation/e2;", "directions", "m0", "(Landroidx/navigation/e2;)V", "n0", "(Landroidx/navigation/e2;Landroidx/navigation/y2;)V", "o0", "(Landroidx/navigation/e2;Landroidx/navigation/t3$a;)V", "Lkotlin/Function1;", "Landroidx/navigation/c3;", "Lkotlin/ExtensionFunctionType;", "builder", "w0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "v0", "(Ljava/lang/String;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "s0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "r0", "(Ljava/lang/Object;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "Landroidx/navigation/t1;", "q", "()Landroidx/navigation/t1;", "T0", "()Landroid/os/Bundle;", "navState", "S0", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/o0;", "owner", "Z0", "(Landroidx/lifecycle/o0;)V", "Landroidx/activity/j1;", "dispatcher", "b1", "(Landroidx/activity/j1;)V", "enabled", "t", "(Z)V", "Landroidx/lifecycle/n2;", "viewModelStore", "c1", "(Landroidx/lifecycle/n2;)V", "navGraphId", "Landroidx/lifecycle/o2;", "R", "(I)Landroidx/lifecycle/o2;", "Landroidx/navigation/p0;", "B", "(I)Landroidx/navigation/p0;", "D", "(Ljava/lang/String;)Landroidx/navigation/p0;", "A", "()Landroidx/navigation/p0;", "E", "(Lkotlin/reflect/KClass;)Landroidx/navigation/p0;", "C", "(Ljava/lang/Object;)Landroidx/navigation/p0;", "a", "Landroid/content/Context;", "F", "()Landroid/content/Context;", "Landroidx/navigation/internal/x;", "b", "Landroidx/navigation/internal/x;", "impl", "Landroidx/navigation/internal/h;", "c", "Landroidx/navigation/internal/h;", "N", "()Landroidx/navigation/internal/h;", "navContext", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "activity", "Landroidx/navigation/x2;", "e", "Landroidx/navigation/x2;", "inflater", "f", "Z", "K", "U0", "deepLinkHandled", "g", "Landroidx/activity/j1;", "onBackPressedDispatcher", "Landroidx/activity/f1;", "h", "Landroidx/activity/f1;", "onBackPressedCallback", "i", "enableOnBackPressedCallback", "Lkotlin/Lazy;", "O", "()Landroidx/navigation/x2;", "navInflater", "L", "()I", "destinationCountOnBackStack", "M", "()Landroidx/navigation/g2;", "X0", "(Landroidx/navigation/g2;)V", "Lkotlinx/coroutines/flow/x0;", "", "G", "()Lkotlinx/coroutines/flow/x0;", "currentBackStack", "S", "visibleEntries", "Landroidx/navigation/u3;", "value", "P", "()Landroidx/navigation/u3;", "a1", "(Landroidx/navigation/u3;)V", "navigatorProvider", "J", "()Landroidx/navigation/a2;", "currentDestination", "H", "currentBackStackEntry", "Lkotlinx/coroutines/flow/i;", "I", "()Lkotlinx/coroutines/flow/i;", "currentBackStackEntryFlow", "Q", "previousBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavController.android.kt\nandroidx/navigation/NavController\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,1206:1\n233#1:1417\n245#1:1418\n238#1:1419\n183#2,2:1207\n2163#2,2:1420\n27#3:1209\n46#3:1210\n32#3,4:1211\n31#3,7:1221\n27#3:1234\n46#3:1235\n32#3,4:1236\n31#3,7:1246\n27#3:1260\n46#3:1261\n32#3,4:1262\n31#3,7:1272\n27#3:1285\n46#3:1286\n32#3,4:1287\n31#3,7:1297\n27#3:1306\n46#3:1307\n32#3,4:1308\n31#3,7:1318\n27#3:1327\n46#3:1328\n32#3,4:1329\n31#3,7:1339\n27#3:1348\n46#3:1349\n32#3,4:1350\n31#3,7:1360\n27#3:1369\n46#3:1370\n32#3,4:1371\n31#3,7:1381\n27#3:1393\n46#3:1394\n32#3,4:1395\n31#3,7:1405\n126#4:1215\n153#4,3:1216\n126#4:1240\n153#4,3:1241\n126#4:1266\n153#4,3:1267\n126#4:1291\n153#4,3:1292\n126#4:1312\n153#4,3:1313\n126#4:1333\n153#4,3:1334\n126#4:1354\n153#4,3:1355\n126#4:1375\n153#4,3:1376\n126#4:1399\n153#4,3:1400\n37#5,2:1219\n37#5,2:1244\n37#5,2:1270\n37#5,2:1295\n37#5,2:1316\n37#5,2:1337\n37#5,2:1358\n37#5,2:1379\n37#5,2:1403\n1#6:1228\n1#6:1230\n1#6:1253\n1#6:1255\n1#6:1279\n1#6:1304\n1#6:1325\n1#6:1346\n1#6:1367\n1#6:1388\n1#6:1412\n106#7:1229\n106#7:1254\n106#7:1280\n106#7:1282\n106#7:1283\n106#7:1284\n106#7:1305\n106#7:1326\n106#7:1347\n106#7:1368\n106#7:1389\n106#7:1391\n106#7:1392\n106#7:1413\n106#7:1415\n90#7:1416\n1872#8,3:1231\n1782#8,4:1256\n46#9:1281\n46#9:1390\n46#9:1414\n*S KotlinDebug\n*F\n+ 1 NavController.android.kt\nandroidx/navigation/NavController\n*L\n-1#1:1417\n-1#1:1418\n-1#1:1419\n71#1:1207,2\n658#1:1420,2\n359#1:1209\n359#1:1210\n359#1:1211,4\n359#1:1221,7\n384#1:1234\n384#1:1235\n384#1:1236,4\n384#1:1246,7\n524#1:1260\n524#1:1261\n524#1:1262,4\n524#1:1272,7\n563#1:1285\n563#1:1286\n563#1:1287,4\n563#1:1297,7\n609#1:1306\n609#1:1307\n609#1:1308,4\n609#1:1318,7\n617#1:1327\n617#1:1328\n617#1:1329,4\n617#1:1339,7\n860#1:1348\n860#1:1349\n860#1:1350,4\n860#1:1360,7\n865#1:1369\n865#1:1370\n865#1:1371,4\n865#1:1381,7\n1045#1:1393\n1045#1:1394\n1045#1:1395,4\n1045#1:1405,7\n359#1:1215\n359#1:1216,3\n384#1:1240\n384#1:1241,3\n524#1:1266\n524#1:1267,3\n563#1:1291\n563#1:1292,3\n609#1:1312\n609#1:1313,3\n617#1:1333\n617#1:1334,3\n860#1:1354\n860#1:1355,3\n865#1:1375\n865#1:1376,3\n1045#1:1399\n1045#1:1400,3\n359#1:1219,2\n384#1:1244,2\n524#1:1270,2\n563#1:1295,2\n609#1:1316,2\n617#1:1337,2\n860#1:1358,2\n865#1:1379,2\n1045#1:1403,2\n359#1:1228\n384#1:1253\n524#1:1279\n563#1:1304\n609#1:1325\n617#1:1346\n860#1:1367\n865#1:1388\n1045#1:1412\n359#1:1229\n384#1:1254\n524#1:1280\n527#1:1282\n544#1:1283\n560#1:1284\n563#1:1305\n609#1:1326\n617#1:1347\n860#1:1368\n865#1:1389\n867#1:1391\n956#1:1392\n1045#1:1413\n1047#1:1415\n1056#1:1416\n365#1:1231,3\n428#1:1256,4\n524#1:1281\n865#1:1390\n1045#1:1414\n*E\n"})
public class y0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f59397q = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f59398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.x f59399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.h f59400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Activity f59401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private x2 f59402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.activity.j1 f59404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.activity.f1 f59405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Lazy f59407j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final String f59396p = "android-support-nav:controller:deepLinkIntent";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final String f59392l = "android-support-nav:controller:deepLinkIds";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final String f59393m = "android-support-nav:controller:deepLinkArgs";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final String f59394n = "android-support-nav:controller:deepLinkExtras";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final String f59395o = "android-support-nav:controller:deepLinkHandled";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final a f59391k = new a();

    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087T¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\u0003R\u0014\u0010\r\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/navigation/y0$a;", "", "<init>", "()V", "", "saveState", "", "a", "(Z)V", "", "KEY_DEEP_LINK_EXTRAS", "Ljava/lang/String;", "b", "KEY_DEEP_LINK_IDS", "KEY_DEEP_LINK_ARGS", "KEY_DEEP_LINK_HANDLED", "KEY_DEEP_LINK_INTENT", "deepLinkSaveState", "Z", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ void b() {
        }

        @JvmStatic
        @z1
        public final void a(boolean z10) {
            y0.f59397q = z10;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0090\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/navigation/y0$b;", "Landroidx/navigation/y3;", "Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "navigator", "<init>", "(Landroidx/navigation/y0;Landroidx/navigation/t3;)V", "Landroidx/navigation/p0;", "backStackEntry", "", "l", "(Landroidx/navigation/p0;)V", "q", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "b", "(Landroidx/navigation/a2;Landroid/os/Bundle;)Landroidx/navigation/p0;", "popUpTo", "", "saveState", "i", "(Landroidx/navigation/p0;Z)V", "j", "entry", "f", "k", "g", "Landroidx/navigation/t3;", "r", "()Landroidx/navigation/t3;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public class b extends y3 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final t3<? extends a2> f59408g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ y0 f59409h;

        public b(@qd.l y0 y0Var, t3<? extends a2> navigator) {
            Intrinsics.p(navigator, "navigator");
            this.f59409h = y0Var;
            this.f59408g = navigator;
        }

        public static Unit o(b bVar, p0 p0Var) {
            super.f(p0Var);
            return Unit.f107790a;
        }

        public static Unit p(b bVar, p0 p0Var, boolean z10) {
            super.i(p0Var, z10);
            return Unit.f107790a;
        }

        private static final Unit s(b bVar, p0 p0Var) {
            super.f(p0Var);
            return Unit.f107790a;
        }

        private static final Unit t(b bVar, p0 p0Var, boolean z10) {
            super.i(p0Var, z10);
            return Unit.f107790a;
        }

        @Override // androidx.navigation.y3
        @qd.l
        public p0 b(@qd.l a2 destination, @qd.m Bundle bundle) {
            Intrinsics.p(destination, "destination");
            return this.f59409h.f59399b.z(destination, bundle);
        }

        @Override // androidx.navigation.y3
        public void f(@qd.l final p0 entry) {
            Intrinsics.p(entry, "entry");
            this.f59409h.f59399b.G0(this, entry, new Function0() { // from class: androidx.navigation.z0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return y0.b.o(this.f59448a, entry);
                }
            });
        }

        @Override // androidx.navigation.y3
        public void i(@qd.l final p0 popUpTo, final boolean z10) {
            Intrinsics.p(popUpTo, "popUpTo");
            this.f59409h.f59399b.a1(this, popUpTo, z10, new Function0() { // from class: androidx.navigation.a1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return y0.b.p(this.f58645a, popUpTo, z10);
                }
            });
        }

        @Override // androidx.navigation.y3
        public void j(@qd.l p0 popUpTo, boolean z10) {
            Intrinsics.p(popUpTo, "popUpTo");
            super.j(popUpTo, z10);
        }

        @Override // androidx.navigation.y3
        public void k(@qd.l p0 entry) {
            Intrinsics.p(entry, "entry");
            super.k(entry);
            this.f59409h.f59399b.t1(entry);
        }

        @Override // androidx.navigation.y3
        public void l(@qd.l p0 backStackEntry) {
            Intrinsics.p(backStackEntry, "backStackEntry");
            this.f59409h.f59399b.u1(this, backStackEntry);
        }

        public final void q(@qd.l p0 backStackEntry) {
            Intrinsics.p(backStackEntry, "backStackEntry");
            super.l(backStackEntry);
        }

        @qd.l
        public final t3<? extends a2> r() {
            return this.f59408g;
        }
    }

    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/navigation/y0$c;", "", "Landroidx/navigation/y0;", "controller", "Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "", "a", "(Landroidx/navigation/y0;Landroidx/navigation/a2;Landroid/os/Bundle;)V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {
        void a(@qd.l y0 y0Var, @qd.l a2 a2Var, @qd.m Bundle bundle);
    }

    /* JADX INFO: compiled from: NavController.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/navigation/y0$d", "Landroidx/activity/f1;", "", "handleOnBackPressed", "()V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends androidx.activity.f1 {
        d() {
            super(false);
        }

        @Override // androidx.activity.f1
        public void handleOnBackPressed() {
            y0.this.A0();
        }
    }

    public y0(@qd.l Context context) {
        Object next;
        Intrinsics.p(context, "context");
        this.f59398a = context;
        this.f59399b = new androidx.navigation.internal.x(this, new Function0() { // from class: androidx.navigation.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return y0.b(this.f59368a);
            }
        });
        this.f59400c = new androidx.navigation.internal.h(context);
        Iterator it = SequencesKt.t(context, new v0()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.f59401d = (Activity) next;
        this.f59405h = new d();
        this.f59406i = true;
        this.f59399b.z0().b(new q2(this.f59399b.z0()));
        this.f59399b.z0().b(new g(this.f59398a));
        this.f59407j = LazyKt.c(new Function0() { // from class: androidx.navigation.w0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return y0.a0(this.f59378a);
            }
        });
    }

    private final int L() {
        ArrayDeque<p0> arrayDequeR = this.f59399b.R();
        int i10 = 0;
        if (arrayDequeR != null && arrayDequeR.isEmpty()) {
            return 0;
        }
        Iterator<p0> it = arrayDequeR.iterator();
        while (it.hasNext()) {
            if (!(it.next().f() instanceof g2) && (i10 = i10 + 1) < 0) {
                CollectionsKt.a0();
                throw null;
            }
        }
        return i10;
    }

    public static /* synthetic */ boolean L0(y0 y0Var, Object obj, boolean z10, boolean z11, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return y0Var.E0(obj, z10, z11);
    }

    public static /* synthetic */ boolean M0(y0 y0Var, String str, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return y0Var.G0(str, z10, z11);
    }

    public static /* synthetic */ boolean N0(y0 y0Var, KClass kClass, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return y0Var.I0(kClass, z10, z11);
    }

    public static boolean O0(y0 y0Var, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.l0
    private final boolean P0(@androidx.annotation.d0 int i10, boolean z10, boolean z11) {
        return this.f59399b.k1(i10, z10, z11);
    }

    static boolean Q0(y0 y0Var, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return y0Var.f59399b.k1(i10, z10, z11);
    }

    @androidx.annotation.l0
    private final boolean V(int[] iArr, Bundle[] bundleArr, boolean z10) {
        a2 a2VarA0;
        g2 g2Var;
        int i10 = 0;
        if (z10) {
            if (!this.f59399b.R().isEmpty()) {
                g2 g2VarY0 = this.f59399b.y0();
                Intrinsics.m(g2VarY0);
                Q0(this, g2VarY0.E(), true, false, 4, null);
            }
            while (i10 < iArr.length) {
                int i11 = iArr[i10];
                int i12 = i10 + 1;
                Bundle bundle = bundleArr[i10];
                final a2 a2VarW = w(this, i11, null, 2, null);
                if (a2VarW == null) {
                    StringBuilder sbA = androidx.appcompat.view.g.a("Deep Linking failed: destination ", a2.f58648f.d(this.f59400c, i11), " cannot be found from the current destination ");
                    sbA.append(J());
                    throw new IllegalStateException(sbA.toString());
                }
                this.f59399b.O0(a2VarW, bundle, d3.a(new Function1() { // from class: androidx.navigation.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return y0.W(a2VarW, this, (c3) obj);
                    }
                }), null);
                i10 = i12;
            }
            this.f59403f = true;
            return true;
        }
        g2 g2VarY02 = this.f59399b.y0();
        int length = iArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            Bundle bundle2 = bundleArr[i13];
            if (i13 == 0) {
                a2VarA0 = this.f59399b.y0();
            } else {
                Intrinsics.m(g2VarY02);
                a2VarA0 = g2VarY02.A0(i14);
            }
            if (a2VarA0 == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + a2.f58648f.d(this.f59400c, i14) + " cannot be found in graph " + g2VarY02);
            }
            if (i13 == iArr.length - 1) {
                y2.a aVar = new y2.a();
                g2 g2VarY03 = this.f59399b.y0();
                Intrinsics.m(g2VarY03);
                y2.a.q(aVar, g2VarY03.E(), true, false, 4, null);
                aVar.b(0);
                aVar.c(0);
                this.f59399b.O0(a2VarA0, bundle2, aVar.a(), null);
            } else if (a2VarA0 instanceof g2) {
                while (true) {
                    g2Var = (g2) a2VarA0;
                    Intrinsics.m(g2Var);
                    if (!(g2Var.A0(g2Var.P0()) instanceof g2)) {
                        break;
                    }
                    a2VarA0 = g2Var.A0(g2Var.P0());
                }
                g2VarY02 = g2Var;
            }
        }
        this.f59403f = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(a2 a2Var, y0 y0Var, c3 navOptions) {
        Intrinsics.p(navOptions, "$this$navOptions");
        navOptions.d(new s0());
        if (a2Var instanceof g2) {
            Iterator it = a2.f58648f.e(a2Var).iterator();
            while (true) {
                if (it.hasNext()) {
                    a2 a2Var2 = (a2) it.next();
                    a2 a2VarJ = y0Var.J();
                    if (Intrinsics.g(a2Var2, a2VarJ != null ? a2VarJ.M() : null)) {
                        break;
                    }
                } else if (f59397q) {
                    navOptions.n(g2.f59067i.d(y0Var.M()).E(), new t0());
                }
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(m anim) {
        Intrinsics.p(anim, "$this$anim");
        anim.e(0);
        anim.f(0);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(a4 popUpTo) {
        Intrinsics.p(popUpTo, "$this$popUpTo");
        popUpTo.d(true);
        return Unit.f107790a;
    }

    private static final Unit Z(y0 y0Var) {
        y0Var.f1();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x2 a0(y0 y0Var) {
        x2 x2Var = y0Var.f59402e;
        return x2Var == null ? new x2(y0Var.f59398a, y0Var.f59399b.z0()) : x2Var;
    }

    public static Unit b(y0 y0Var) {
        y0Var.f1();
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean d1() {
        int i10 = 0;
        if (this.f59403f) {
            Activity activity = this.f59401d;
            Intrinsics.m(activity);
            Intent intent = activity.getIntent();
            Bundle extras = intent.getExtras();
            Intrinsics.m(extras);
            int[] intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            Intrinsics.m(intArray);
            List<Integer> listKz = ArraysKt.kz(intArray);
            ArrayList parcelableArrayList = extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
            ArrayList arrayList = (ArrayList) listKz;
            if (arrayList.size() >= 2) {
                int iIntValue = ((Number) CollectionsKt.Q0(listKz)).intValue();
                if (parcelableArrayList != null) {
                }
                a2 a2VarY = y(this, M(), iIntValue, false, null, 4, null);
                if (a2VarY instanceof g2) {
                    iIntValue = g2.f59067i.d((g2) a2VarY).E();
                }
                a2 a2VarJ = J();
                if (a2VarJ != null && iIntValue == a2VarJ.E()) {
                    t1 t1VarQ = q();
                    MapsKt.z();
                    Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    androidx.savedstate.n.A(bundleB, "android-support-nav:controller:deepLinkIntent", intent);
                    Bundle bundle = extras.getBundle("android-support-nav:controller:deepLinkExtras");
                    if (bundle != null) {
                        bundleB.putAll(bundle);
                    }
                    t1VarQ.p(bundleB);
                    int size = arrayList.size();
                    int i11 = 0;
                    while (true) {
                        Bundle bundle2 = null;
                        if (i11 >= size) {
                            t1VarQ.l().B(null);
                            Activity activity2 = this.f59401d;
                            if (activity2 == null) {
                                return true;
                            }
                            activity2.finish();
                            return true;
                        }
                        Object obj = arrayList.get(i11);
                        i11++;
                        int i12 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.b0();
                            throw null;
                        }
                        int iIntValue2 = ((Number) obj).intValue();
                        if (parcelableArrayList != null) {
                            bundle2 = (Bundle) parcelableArrayList.get(i10);
                        }
                        t1VarQ.f(iIntValue2, bundle2);
                        i10 = i12;
                    }
                }
            }
        }
        return false;
    }

    private final boolean e1() {
        Bundle bundleJ;
        a2 a2VarJ = J();
        Intrinsics.m(a2VarJ);
        int iE = a2VarJ.E();
        for (g2 g2VarM = a2VarJ.M(); g2VarM != null; g2VarM = g2VarM.M()) {
            if (g2VarM.P0() != iE) {
                MapsKt.z();
                Pair[] pairArr = new Pair[0];
                Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                Activity activity = this.f59401d;
                if (activity != null) {
                    Intrinsics.m(activity);
                    if (activity.getIntent() != null) {
                        Activity activity2 = this.f59401d;
                        Intrinsics.m(activity2);
                        if (activity2.getIntent().getData() != null) {
                            Activity activity3 = this.f59401d;
                            Intrinsics.m(activity3);
                            Intent intent = activity3.getIntent();
                            Intrinsics.o(intent, "getIntent(...)");
                            androidx.savedstate.n.A(bundleB, "android-support-nav:controller:deepLinkIntent", intent);
                            g2 g2VarR0 = this.f59399b.r0();
                            Activity activity4 = this.f59401d;
                            Intrinsics.m(activity4);
                            Intent intent2 = activity4.getIntent();
                            Intrinsics.o(intent2, "getIntent(...)");
                            a2.c cVarU0 = g2VarR0.U0(d1.a(intent2), true, true, g2VarR0);
                            if ((cVarU0 != null ? cVarU0.c() : null) != null && (bundleJ = cVarU0.b().j(cVarU0.c())) != null) {
                                bundleB.putAll(bundleJ);
                            }
                        }
                    }
                }
                t1 t1Var = new t1(this);
                t1.w(t1Var, g2VarM.E(), null, 2, null);
                t1Var.p(bundleB);
                t1Var.l().B(null);
                Activity activity5 = this.f59401d;
                if (activity5 != null) {
                    activity5.finish();
                }
                return true;
            }
            iE = g2VarM.E();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f1() {
        boolean z10;
        androidx.activity.f1 f1Var = this.f59405h;
        if (this.f59406i) {
            z10 = L() > 1;
        }
        f1Var.setEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context i(Context it) {
        Intrinsics.p(it, "it");
        if (it instanceof ContextWrapper) {
            return ((ContextWrapper) it).getBaseContext();
        }
        return null;
    }

    @androidx.annotation.l0
    private final void l0(a2 a2Var, Bundle bundle, y2 y2Var, t3.a aVar) {
        this.f59399b.O0(a2Var, bundle, y2Var, aVar);
    }

    @JvmStatic
    @z1
    public static final void s(boolean z10) {
        f59391k.getClass();
        f59397q = z10;
    }

    public static a2 w(y0 y0Var, int i10, a2 a2Var, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestination");
        }
        if ((i11 & 2) != 0) {
            a2Var = null;
        }
        return y0Var.f59399b.J(i10, a2Var);
    }

    public static /* synthetic */ void x0(y0 y0Var, Object obj, y2 y2Var, t3.a aVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i10 & 2) != 0) {
            y2Var = null;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        y0Var.r0(obj, y2Var, aVar);
    }

    public static /* synthetic */ a2 y(y0 y0Var, a2 a2Var, int i10, boolean z10, a2 a2Var2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findDestinationComprehensive");
        }
        if ((i11 & 4) != 0) {
            a2Var2 = null;
        }
        return y0Var.x(a2Var, i10, z10, a2Var2);
    }

    public static /* synthetic */ void y0(y0 y0Var, String str, y2 y2Var, t3.a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
        }
        if ((i10 & 2) != 0) {
            y2Var = null;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        y0Var.v0(str, y2Var, aVar);
    }

    private final String z(int[] iArr) {
        return this.f59399b.O(iArr);
    }

    public final <T> p0 A() {
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.l0
    public boolean A0() {
        return this.f59399b.b1();
    }

    @qd.l
    public p0 B(@androidx.annotation.d0 int i10) {
        return this.f59399b.S(i10);
    }

    @androidx.annotation.l0
    public boolean B0(@androidx.annotation.d0 int i10, boolean z10) {
        return this.f59399b.d1(i10, z10, false);
    }

    @qd.l
    public final <T> p0 C(@qd.l T route) {
        Intrinsics.p(route, "route");
        return this.f59399b.T(route);
    }

    @androidx.annotation.l0
    public boolean C0(@androidx.annotation.d0 int i10, boolean z10, boolean z11) {
        return this.f59399b.d1(i10, z10, z11);
    }

    @qd.l
    public final p0 D(@qd.l String route) {
        Intrinsics.p(route, "route");
        return this.f59399b.U(route);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> boolean D0(@qd.l T route, boolean z10) {
        Intrinsics.p(route, "route");
        return L0(this, route, z10, false, 4, null);
    }

    @qd.l
    public final <T> p0 E(@qd.l KClass<T> route) {
        Intrinsics.p(route, "route");
        return this.f59399b.V(route);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> boolean E0(@qd.l T route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        return this.f59399b.e1(route, z10, z11);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Context F() {
        return this.f59398a;
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final boolean F0(@qd.l String route, boolean z10) {
        Intrinsics.p(route, "route");
        return M0(this, route, z10, false, 4, null);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final kotlinx.coroutines.flow.x0<List<p0>> G() {
        return this.f59399b.a0();
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final boolean G0(@qd.l String route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        return this.f59399b.f1(route, z10, z11);
    }

    @qd.m
    public p0 H() {
        return this.f59399b.b0();
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> boolean H0(@qd.l KClass<T> route, boolean z10) {
        Intrinsics.p(route, "route");
        return N0(this, route, z10, false, 4, null);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<p0> I() {
        return kotlinx.coroutines.flow.k.k(this.f59399b.x0());
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> boolean I0(@qd.l KClass<T> route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        return this.f59399b.g1(route, z10, z11);
    }

    @qd.m
    public a2 J() {
        return this.f59399b.c0();
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> boolean J0(boolean z10) {
        Intrinsics.P();
        throw null;
    }

    public final boolean K() {
        return this.f59403f;
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> boolean K0(boolean z10, boolean z11) {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @androidx.annotation.l0
    public g2 M() {
        return this.f59399b.e0();
    }

    @qd.l
    public final androidx.navigation.internal.h N() {
        return this.f59400c;
    }

    @qd.l
    public x2 O() {
        return (x2) this.f59407j.getValue();
    }

    @qd.l
    public u3 P() {
        return this.f59399b.k0();
    }

    @qd.m
    public p0 Q() {
        return this.f59399b.q0();
    }

    @qd.l
    public androidx.lifecycle.o2 R(@androidx.annotation.d0 int i10) {
        return this.f59399b.u0(i10);
    }

    public void R0(@qd.l c listener) {
        Intrinsics.p(listener, "listener");
        this.f59399b.v1(listener);
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<List<p0>> S() {
        return this.f59399b.v0();
    }

    @androidx.annotation.i
    public void S0(@qd.m Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(this.f59398a.getClassLoader());
        }
        this.f59399b.w1(bundle);
        if (bundle != null) {
            Boolean boolN = androidx.savedstate.f.n(bundle, "android-support-nav:controller:deepLinkHandled");
            this.f59403f = boolN != null ? boolN.booleanValue() : false;
        }
    }

    @androidx.annotation.l0
    public boolean T(@qd.m Intent intent) {
        int[] intArray;
        g2 g2VarR0;
        a2.c cVarU0;
        Bundle bundle;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            } catch (Exception unused) {
                intent.toString();
                intArray = null;
            }
        } else {
            intArray = null;
        }
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle2 != null) {
            bundleB.putAll(bundle2);
        }
        if ((intArray == null || intArray.length == 0) && (cVarU0 = (g2VarR0 = this.f59399b.r0()).U0(d1.a(intent), true, true, g2VarR0)) != null) {
            a2 a2VarB = cVarU0.b();
            int[] iArrN = a2.n(a2VarB, null, 1, null);
            Bundle bundleJ = a2VarB.j(cVarU0.c());
            if (bundleJ != null) {
                bundleB.putAll(bundleJ);
            }
            intArray = iArrN;
            parcelableArrayList = null;
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        String strO = this.f59399b.O(intArray);
        if (strO != null) {
            androidx.navigation.internal.b.f59112a.a("NavController", "Could not find destination " + strO + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        androidx.savedstate.n.A(bundleB, "android-support-nav:controller:deepLinkIntent", intent);
        int length = intArray.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i10 = 0; i10 < length; i10++) {
            MapsKt.z();
            Pair[] pairArr2 = new Pair[0];
            Bundle bundleB2 = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            bundleB2.putAll(bundleB);
            if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i10)) != null) {
                bundleB2.putAll(bundle);
            }
            bundleArr[i10] = bundleB2;
        }
        int flags = intent.getFlags();
        int i11 = 268435456 & flags;
        if (i11 == 0 || (flags & 32768) != 0) {
            V(intArray, bundleArr, i11 != 0);
            return true;
        }
        intent.addFlags(32768);
        androidx.core.app.q0 q0VarJ = androidx.core.app.q0.j(this.f59398a);
        q0VarJ.c(intent);
        q0VarJ.B(null);
        Activity activity = this.f59401d;
        if (activity != null) {
            activity.finish();
            activity.overridePendingTransition(0, 0);
        }
        return true;
    }

    @qd.m
    @androidx.annotation.i
    public Bundle T0() {
        Bundle bundleB1 = this.f59399b.B1();
        if (this.f59403f) {
            if (bundleB1 == null) {
                MapsKt.z();
                Pair[] pairArr = new Pair[0];
                bundleB1 = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            }
            bundleB1.putBoolean("android-support-nav:controller:deepLinkHandled", this.f59403f);
        }
        return bundleB1;
    }

    @androidx.annotation.l0
    public final boolean U(@qd.l y1 request) {
        Intrinsics.p(request, "request");
        g2 g2VarR0 = this.f59399b.r0();
        a2.c cVarU0 = g2VarR0.U0(request, true, true, g2VarR0);
        if (cVarU0 == null) {
            return false;
        }
        a2 a2VarB = cVarU0.b();
        int[] iArrN = a2.n(a2VarB, null, 1, null);
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleJ = a2VarB.j(cVarU0.c());
        if (bundleJ != null) {
            bundleB.putAll(bundleJ);
        }
        int length = iArrN.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i10 = 0; i10 < length; i10++) {
            MapsKt.z();
            Pair[] pairArr2 = new Pair[0];
            Bundle bundleB2 = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            bundleB2.putAll(bundleB);
            bundleArr[i10] = bundleB2;
        }
        V(iArrN, bundleArr, true);
        return true;
    }

    public final void U0(boolean z10) {
        this.f59403f = z10;
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void V0(@androidx.annotation.n0 int i10) {
        this.f59399b.F1(O().b(i10), null);
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void W0(@androidx.annotation.n0 int i10, @qd.m Bundle bundle) {
        this.f59399b.F1(O().b(i10), bundle);
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void X0(@qd.l g2 graph) {
        Intrinsics.p(graph, "graph");
        this.f59399b.E1(graph);
    }

    @androidx.annotation.i
    @androidx.annotation.l0
    public void Y0(@qd.l g2 graph, @qd.m Bundle bundle) {
        Intrinsics.p(graph, "graph");
        this.f59399b.F1(graph, bundle);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void Z0(@qd.l androidx.lifecycle.o0 owner) {
        Intrinsics.p(owner, "owner");
        this.f59399b.H1(owner);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void a1(@qd.l u3 value) {
        Intrinsics.p(value, "value");
        this.f59399b.I1(value);
    }

    @androidx.annotation.l0
    public void b0(@androidx.annotation.d0 int i10) {
        c0(i10, null);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void b1(@qd.l androidx.activity.j1 dispatcher) throws Exception {
        Intrinsics.p(dispatcher, "dispatcher");
        if (dispatcher.equals(this.f59404g)) {
            return;
        }
        androidx.lifecycle.o0 o0VarH0 = this.f59399b.h0();
        if (o0VarH0 == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        this.f59405h.remove();
        this.f59404g = dispatcher;
        dispatcher.f(o0VarH0, this.f59405h);
        androidx.lifecycle.d0 lifecycle = o0VarH0.getLifecycle();
        lifecycle.g(this.f59399b.g0());
        lifecycle.c(this.f59399b.g0());
    }

    @androidx.annotation.l0
    public void c0(@androidx.annotation.d0 int i10, @qd.m Bundle bundle) {
        d0(i10, bundle, null);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void c1(@qd.l androidx.lifecycle.n2 viewModelStore) {
        Intrinsics.p(viewModelStore, "viewModelStore");
        this.f59399b.N1(viewModelStore);
    }

    @androidx.annotation.l0
    public void d0(@androidx.annotation.d0 int i10, @qd.m Bundle bundle, @qd.m y2 y2Var) {
        e0(i10, bundle, y2Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    @androidx.annotation.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e0(@androidx.annotation.d0 int i10, @qd.m Bundle bundle, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        int iB;
        Bundle bundleB;
        a2 a2VarY0 = this.f59399b.R().isEmpty() ? this.f59399b.y0() : this.f59399b.R().last().f();
        if (a2VarY0 == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + org.apache.commons.io.j.f116242a);
        }
        f0 f0VarQ = a2VarY0.q(i10);
        if (f0VarQ != null) {
            if (y2Var == null) {
                y2Var = f0VarQ.c();
            }
            iB = f0VarQ.b();
            Bundle bundleA = f0VarQ.a();
            if (bundleA != null) {
                MapsKt.z();
                Pair[] pairArr = new Pair[0];
                bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                bundleB.putAll(bundleA);
            }
            if (bundle != null) {
                if (bundleB == null) {
                    MapsKt.z();
                    Pair[] pairArr2 = new Pair[0];
                    bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
                }
                bundleB.putAll(bundle);
            }
            if (iB != 0 && y2Var != null && (y2Var.f() != -1 || y2Var.g() != null || y2Var.h() != null)) {
                if (y2Var.g() != null) {
                    String strG = y2Var.g();
                    Intrinsics.m(strG);
                    M0(this, strG, y2Var.j(), false, 4, null);
                    return;
                } else if (y2Var.h() != null) {
                    KClass<?> kClassH = y2Var.h();
                    Intrinsics.m(kClassH);
                    B0(androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(kClassH)), y2Var.j());
                    return;
                } else {
                    if (y2Var.f() != -1) {
                        B0(y2Var.f(), y2Var.j());
                        return;
                    }
                    return;
                }
            }
            if (iB != 0) {
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            }
            a2 a2VarW = w(this, iB, null, 2, null);
            if (a2VarW != null) {
                this.f59399b.O0(a2VarW, bundleB, y2Var, aVar);
                return;
            }
            a2.b bVar = a2.f58648f;
            String strD = bVar.d(this.f59400c, iB);
            if (f0VarQ == null) {
                throw new IllegalArgumentException("Navigation action/destination " + strD + " cannot be found from the current destination " + a2VarY0);
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Navigation destination ", strD, " referenced from action ");
            sbA.append(bVar.d(this.f59400c, i10));
            sbA.append(" cannot be found from the current destination ");
            sbA.append(a2VarY0);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        iB = i10;
        bundleB = null;
        if (bundle != null) {
        }
        if (iB != 0) {
        }
        if (iB != 0) {
        }
    }

    @androidx.annotation.l0
    public void f0(@qd.l Uri deepLink) {
        Intrinsics.p(deepLink, "deepLink");
        this.f59399b.L0(new y1(deepLink, null, null));
    }

    @androidx.annotation.l0
    public void g0(@qd.l Uri deepLink, @qd.m y2 y2Var) {
        Intrinsics.p(deepLink, "deepLink");
        this.f59399b.M0(new y1(deepLink, null, null), y2Var);
    }

    public final void g1(@qd.l y1 request, @qd.l Bundle args) {
        Intrinsics.p(request, "request");
        Intrinsics.p(args, "args");
        Intent intent = new Intent();
        intent.setDataAndType(request.c(), request.b());
        intent.setAction(request.a());
        androidx.savedstate.n.A(args, "android-support-nav:controller:deepLinkIntent", intent);
    }

    @androidx.annotation.l0
    public void h0(@qd.l Uri deepLink, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(deepLink, "deepLink");
        this.f59399b.N0(new y1(deepLink, null, null), y2Var, aVar);
    }

    @androidx.annotation.l0
    public void i0(@qd.l y1 request) {
        Intrinsics.p(request, "request");
        this.f59399b.L0(request);
    }

    public void j(@qd.l c listener) {
        Intrinsics.p(listener, "listener");
        this.f59399b.r(listener);
    }

    @androidx.annotation.l0
    public void j0(@qd.l y1 request, @qd.m y2 y2Var) {
        Intrinsics.p(request, "request");
        this.f59399b.M0(request, y2Var);
    }

    public final boolean k() {
        Activity activity;
        if (this.f59403f || (activity = this.f59401d) == null) {
            return false;
        }
        Intrinsics.m(activity);
        return T(activity.getIntent());
    }

    @androidx.annotation.l0
    public void k0(@qd.l y1 request, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(request, "request");
        this.f59399b.N0(request, y2Var, aVar);
    }

    @androidx.annotation.l0
    public final <T> boolean l() {
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.l0
    public final boolean m(@androidx.annotation.d0 int i10) {
        return this.f59399b.s(i10);
    }

    @androidx.annotation.l0
    public void m0(@qd.l e2 directions) {
        Intrinsics.p(directions, "directions");
        d0(directions.f(), directions.e(), null);
    }

    @androidx.annotation.l0
    public final <T> boolean n(@qd.l T route) {
        Intrinsics.p(route, "route");
        return this.f59399b.t(route);
    }

    @androidx.annotation.l0
    public void n0(@qd.l e2 directions, @qd.m y2 y2Var) {
        Intrinsics.p(directions, "directions");
        d0(directions.f(), directions.e(), y2Var);
    }

    @androidx.annotation.l0
    public final boolean o(@qd.l String route) {
        Intrinsics.p(route, "route");
        return this.f59399b.u(route);
    }

    @androidx.annotation.l0
    public void o0(@qd.l e2 directions, @qd.l t3.a navigatorExtras) {
        Intrinsics.p(directions, "directions");
        Intrinsics.p(navigatorExtras, "navigatorExtras");
        e0(directions.f(), directions.e(), null, navigatorExtras);
    }

    @androidx.annotation.l0
    public final <T> boolean p(@qd.l KClass<T> route) {
        Intrinsics.p(route, "route");
        return this.f59399b.v(route);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> void p0(@qd.l T route) {
        Intrinsics.p(route, "route");
        x0(this, route, null, null, 6, null);
    }

    @qd.l
    public t1 q() {
        return new t1(this);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> void q0(@qd.l T route, @qd.m y2 y2Var) {
        Intrinsics.p(route, "route");
        x0(this, route, y2Var, null, 4, null);
    }

    @qd.l
    public final b r(@qd.l t3<? extends a2> navigator) {
        Intrinsics.p(navigator, "navigator");
        return new b(this, navigator);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final <T> void r0(@qd.l T route, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(route, "route");
        this.f59399b.P0(route, y2Var, aVar);
    }

    @androidx.annotation.l0
    public final <T> void s0(@qd.l T route, @qd.l Function1<? super c3, Unit> builder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        this.f59399b.Q0(route, builder);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void t(boolean z10) {
        this.f59406i = z10;
        f1();
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final void t0(@qd.l String route) {
        Intrinsics.p(route, "route");
        y0(this, route, null, null, 6, null);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2 u(@androidx.annotation.d0 int i10, @qd.m a2 a2Var) {
        return this.f59399b.J(i10, a2Var);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final void u0(@qd.l String route, @qd.m y2 y2Var) {
        Intrinsics.p(route, "route");
        y0(this, route, y2Var, null, 4, null);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2 v(@qd.l String route) {
        Intrinsics.p(route, "route");
        return this.f59399b.K(route);
    }

    @JvmOverloads
    @androidx.annotation.l0
    public final void v0(@qd.l String route, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(route, "route");
        this.f59399b.R0(route, y2Var, aVar);
    }

    @androidx.annotation.l0
    public final void w0(@qd.l String route, @qd.l Function1<? super c3, Unit> builder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        this.f59399b.S0(route, builder);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2 x(@qd.l a2 a2Var, @androidx.annotation.d0 int i10, boolean z10, @qd.m a2 a2Var2) {
        Intrinsics.p(a2Var, "<this>");
        return this.f59399b.M(a2Var, i10, z10, a2Var2);
    }

    @androidx.annotation.l0
    public boolean z0() {
        Intent intent;
        if (L() != 1) {
            return A0();
        }
        Activity activity = this.f59401d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        return (extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) != null ? d1() : e1();
    }
}