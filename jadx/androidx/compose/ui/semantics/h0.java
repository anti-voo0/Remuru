package androidx.compose.ui.semantics;

import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.t4;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007\u001aD\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u001e\b\b\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bH\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a4\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0005\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\u000f\u0010\u0007\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0011*\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0013\u001a\u0011\u0010\u0017\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u0011\u0010\u0018\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0013\u001a\u0011\u0010\u0019\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0013\u001a\u0011\u0010\u001a\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0013\u001a\u0019\u0010\u001c\u001a\u00020\u0011*\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\"\u001a\u00020\u0011*\u00020\u00102\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010$\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b$\u0010\u0013\u001a9\u0010)\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u001a\u0010(\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\b)\u0010*\u001a-\u0010,\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\b,\u0010-\u001a-\u0010.\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\b.\u0010-\u001aW\u00103\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000328\u0010(\u001a4\u0012\u0013\u0012\u00110/¢\u0006\f\b0\u0012\b\b\u0004\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110/¢\u0006\f\b0\u0012\b\b\u0004\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b3\u00104\u001aD\u00108\u001a\u00020\u0011*\u00020\u001021\u0010(\u001a-\b\u0001\u0012\u0013\u0012\u001105¢\u0006\f\b0\u0012\b\b\u0004\u0012\u0004\b\b(6\u0012\n\u0012\b\u0012\u0004\u0012\u00020507\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\b¢\u0006\u0004\b8\u00109\u001a1\u0010:\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r0\u001e¢\u0006\u0004\b:\u0010*\u001a5\u0010<\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eH\u0007¢\u0006\u0004\b<\u0010*\u001a3\u0010>\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\b>\u0010*\u001a3\u0010?\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\b?\u0010*\u001a3\u0010@\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\b@\u0010*\u001a3\u0010A\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\bA\u0010*\u001a3\u0010B\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\bB\u0010*\u001a-\u0010C\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bC\u0010-\u001a3\u0010D\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e¢\u0006\u0004\bD\u0010*\u001a5\u0010G\u001a\u00020\u0011*\u00020\u00102\u0006\u0010F\u001a\u00020E2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bG\u0010H\u001a/\u0010I\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+H\u0007¢\u0006\u0004\bI\u0010-\u001al\u0010N\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032M\u0010(\u001aI\u0012\u0013\u0012\u00110 ¢\u0006\f\b0\u0012\b\b\u0004\u0012\u0004\b\b(K\u0012\u0013\u0012\u00110 ¢\u0006\f\b0\u0012\b\b\u0004\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\r¢\u0006\f\b0\u0012\b\b\u0004\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020\r\u0018\u00010J¢\u0006\u0004\bN\u0010O\u001a-\u0010P\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bP\u0010-\u001a-\u0010Q\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bQ\u0010-\u001a-\u0010R\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bR\u0010-\u001a-\u0010S\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bS\u0010-\u001a-\u0010T\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bT\u0010-\u001a-\u0010U\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bU\u0010-\u001a-\u0010V\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bV\u0010-\u001a-\u0010W\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bW\u0010-\u001a-\u0010X\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bX\u0010-\u001a-\u0010Y\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bY\u0010-\u001a-\u0010Z\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010+¢\u0006\u0004\bZ\u0010-\u001a-\u0010[\u001a\u00020\u0011*\u00020\u00102\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0+¢\u0006\u0004\b[\u0010-\"(\u0010`\u001a\u00020\u0003*\u00020\u00102\u0006\u0010\\\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010\u001d\"/\u0010f\u001a\u00020\u0003*\u00020\u00102\u0006\u0010a\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bb\u0010^\"\u0004\bc\u0010\u001d*\u0004\bd\u0010e\"/\u0010m\u001a\u00020g*\u00020\u00102\u0006\u0010a\u001a\u00020g8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k*\u0004\bl\u0010e\"/\u0010q\u001a\u00020\u0003*\u00020\u00102\u0006\u0010a\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bn\u0010^\"\u0004\bo\u0010\u001d*\u0004\bp\u0010e\"/\u0010w\u001a\u00020r*\u00020\u00102\u0006\u0010a\u001a\u00020r8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0000\u0010s\"\u0004\bt\u0010u*\u0004\bv\u0010e\"/\u0010}\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{*\u0004\b|\u0010e\"8\u0010\u0082\u0001\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0087\u008e\u0002¢\u0006\u001a\u0012\u0005\b\u0080\u0001\u0010\u0013\u001a\u0004\b~\u0010y\"\u0004\b\u007f\u0010{*\u0005\b\u0081\u0001\u0010e\"3\u0010\u0086\u0001\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0083\u0001\u0010y\"\u0005\b\u0084\u0001\u0010{*\u0005\b\u0085\u0001\u0010e\"3\u0010\u008a\u0001\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0087\u0001\u0010y\"\u0005\b\u0088\u0001\u0010{*\u0005\b\u0089\u0001\u0010e\"7\u0010\u0091\u0001\u001a\u00030\u008b\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030\u008b\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001*\u0005\b\u0090\u0001\u0010e\"6\u0010\u0097\u0001\u001a\u00030\u0092\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030\u0092\u00018F@FX\u0086\u008e\u0002¢\u0006\u0016\u001a\u0005\b1\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001*\u0005\b\u0096\u0001\u0010e\"5\u0010\u009d\u0001\u001a\u00020=*\u00020\u00102\u0006\u0010a\u001a\u00020=8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001*\u0005\b\u009c\u0001\u0010e\"5\u0010£\u0001\u001a\u00020/*\u00020\u00102\u0006\u0010a\u001a\u00020/8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001*\u0005\b¢\u0001\u0010e\"7\u0010ª\u0001\u001a\u00030¤\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030¤\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001*\u0005\b©\u0001\u0010e\"7\u0010®\u0001\u001a\u00030¤\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030¤\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b«\u0001\u0010¦\u0001\"\u0006\b¬\u0001\u0010¨\u0001*\u0005\b\u00ad\u0001\u0010e\"5\u0010³\u0001\u001a\u00030¯\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030¯\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b°\u0001\u0010s\"\u0005\b±\u0001\u0010u*\u0005\b²\u0001\u0010e\"3\u0010·\u0001\u001a\u00020\u0003*\u00020\u00102\u0006\u0010a\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b´\u0001\u0010^\"\u0005\bµ\u0001\u0010\u001d*\u0005\b¶\u0001\u0010e\"-\u0010¼\u0001\u001a\u00020;*\u00020\u00102\u0006\u0010\\\u001a\u00020;8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001\"5\u0010À\u0001\u001a\u00020;*\u00020\u00102\u0006\u0010a\u001a\u00020;8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b½\u0001\u0010¹\u0001\"\u0006\b¾\u0001\u0010»\u0001*\u0005\b¿\u0001\u0010e\"3\u0010Ä\u0001\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\bÁ\u0001\u0010y\"\u0005\bÂ\u0001\u0010{*\u0005\bÃ\u0001\u0010e\"5\u0010È\u0001\u001a\u00020;*\u00020\u00102\u0006\u0010a\u001a\u00020;8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÅ\u0001\u0010¹\u0001\"\u0006\bÆ\u0001\u0010»\u0001*\u0005\bÇ\u0001\u0010e\"5\u0010Ì\u0001\u001a\u00020;*\u00020\u00102\u0006\u0010a\u001a\u00020;8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÉ\u0001\u0010¹\u0001\"\u0006\bÊ\u0001\u0010»\u0001*\u0005\bË\u0001\u0010e\"7\u0010Ó\u0001\u001a\u00030Í\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030Í\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001*\u0005\bÒ\u0001\u0010e\";\u0010Ù\u0001\u001a\u0005\u0018\u00010Í\u0001*\u00020\u00102\t\u0010a\u001a\u0005\u0018\u00010Í\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001*\u0005\bØ\u0001\u0010e\":\u0010Þ\u0001\u001a\u00020E*\u00020\u00102\u0006\u0010a\u001a\u00020E8G@GX\u0087\u008e\u0002¢\u0006\u001c\u0012\u0005\bÜ\u0001\u0010\u0013\u001a\u0005\bÚ\u0001\u0010s\"\u0005\bÛ\u0001\u0010u*\u0005\bÝ\u0001\u0010e\"3\u0010â\u0001\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\bß\u0001\u0010y\"\u0005\bà\u0001\u0010{*\u0005\bá\u0001\u0010e\"7\u0010é\u0001\u001a\u00030ã\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030ã\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001*\u0005\bè\u0001\u0010e\"7\u0010ð\u0001\u001a\u00030ê\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030ê\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001*\u0005\bï\u0001\u0010e\"7\u0010÷\u0001\u001a\u00030ñ\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030ñ\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001*\u0005\bö\u0001\u0010e\"7\u0010þ\u0001\u001a\u00030ø\u0001*\u00020\u00102\u0007\u0010a\u001a\u00030ø\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001*\u0005\bý\u0001\u0010e\"3\u0010\u0082\u0002\u001a\u00020\r*\u00020\u00102\u0006\u0010a\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\bÿ\u0001\u0010y\"\u0005\b\u0080\u0002\u0010{*\u0005\b\u0081\u0002\u0010e\"3\u0010\u0086\u0002\u001a\u00020 *\u00020\u00102\u0006\u0010a\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0083\u0002\u0010s\"\u0005\b\u0084\u0002\u0010u*\u0005\b\u0085\u0002\u0010e\"7\u0010\u008d\u0002\u001a\u00030\u0087\u0002*\u00020\u00102\u0007\u0010a\u001a\u00030\u0087\u00028F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002*\u0005\b\u008c\u0002\u0010e\"E\u0010\u0095\u0002\u001a\n\u0012\u0005\u0012\u00030\u008f\u00020\u008e\u0002*\u00020\u00102\u000e\u0010a\u001a\n\u0012\u0005\u0012\u00030\u008f\u00020\u008e\u00028F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002*\u0005\b\u0094\u0002\u0010e¨\u0006\u0096\u0002"}, d2 = {"T", "s2", "()Ljava/lang/Object;", "", "name", "Landroidx/compose/ui/semantics/j0;", "a", "(Ljava/lang/String;)Landroidx/compose/ui/semantics/j0;", "Lkotlin/Function2;", "mergePolicy", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/semantics/j0;", "Lkotlin/Function;", "", "Landroidx/compose/ui/semantics/a;", "c", "Landroidx/compose/ui/semantics/k0;", "", "C0", "(Landroidx/compose/ui/semantics/k0;)V", "r2", "n", "H0", "D0", "q1", "m", "l1", "description", "q", "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V", "Lkotlin/Function1;", "", "", "mapping", "E0", "(Landroidx/compose/ui/semantics/k0;Lkotlin/jvm/functions/Function1;)V", "y1", "label", "", "Landroidx/compose/ui/text/m4;", "action", "q0", "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "V0", "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "b1", "", "Lkotlin/ParameterName;", "x", "y", "t1", "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Lo0/g;", "offset", "Lkotlin/coroutines/Continuation;", "v1", "(Landroidx/compose/ui/semantics/k0;Lkotlin/jvm/functions/Function2;)V", "w1", "Landroidx/compose/ui/text/f;", "T0", "Landroidx/compose/ui/autofill/b0;", "X0", "R1", "e2", "j2", "p2", "e", "F0", "Landroidx/compose/ui/text/input/t;", "imeActionType", "Z0", "(Landroidx/compose/ui/semantics/k0;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "o1", "Lkotlin/Function3;", "startIndex", "endIndex", "relativeToOriginalText", "W1", "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "i", "k", "m1", "r", "g", "o", "r1", "j1", "d1", "f1", "h1", "d0", "value", "z", "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/String;", "D1", "contentDescription", "<set-?>", "j0", "b2", "getStateDescription$delegate", "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/Object;", "stateDescription", "Landroidx/compose/ui/semantics/m;", "Z", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/semantics/m;", "T1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/m;)V", "getProgressBarRangeInfo$delegate", "progressBarRangeInfo", "X", "Q1", "getPaneTitle$delegate", "paneTitle", "Landroidx/compose/ui/semantics/k;", "(Landroidx/compose/ui/semantics/k0;)I", "O1", "(Landroidx/compose/ui/semantics/k0;I)V", "getLiveRegion$delegate", "liveRegion", "I", "(Landroidx/compose/ui/semantics/k0;)Z", "J1", "(Landroidx/compose/ui/semantics/k0;Z)V", "getFocused$delegate", "focused", "I0", "B1", "J0", "isContainer$delegate", "isContainer", "R0", "m2", "isTraversalGroup$delegate", "isTraversalGroup", "N0", "Y1", "isSensitiveData$delegate", "isSensitiveData", "Landroidx/compose/ui/autofill/z;", "A", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/autofill/z;", "E1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V", "getContentType$delegate", "contentType", "Landroidx/compose/ui/autofill/x;", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/autofill/x;", "C1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/x;)V", "getContentDataType$delegate", "contentDataType", "G", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/autofill/b0;", "I1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)V", "getFillableData$delegate", "fillableData", "y0", "(Landroidx/compose/ui/semantics/k0;)F", "n2", "(Landroidx/compose/ui/semantics/k0;F)V", "getTraversalIndex$delegate", "traversalIndex", "Landroidx/compose/ui/semantics/p;", "K", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/semantics/p;", "K1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/p;)V", "getHorizontalScrollAxisRange$delegate", "horizontalScrollAxisRange", "A0", "o2", "getVerticalScrollAxisRange$delegate", "verticalScrollAxisRange", "Landroidx/compose/ui/semantics/n;", "b0", "U1", "getRole$delegate", "role", "l0", "c2", "getTestTag$delegate", "testTag", "n0", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/text/f;", "d2", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V", "text", "u0", "i2", "getTextSubstitution$delegate", "textSubstitution", "P0", "a2", "isShowingTextSubstitution$delegate", "isShowingTextSubstitution", "P", "M1", "getInputText$delegate", "inputText", "E", "H1", "getEditableText$delegate", "editableText", "Landroidx/compose/ui/text/t4;", "s0", "(Landroidx/compose/ui/semantics/k0;)J", "h2", "(Landroidx/compose/ui/semantics/k0;J)V", "getTextSelectionRange$delegate", "textSelectionRange", "o0", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/text/t4;", "g2", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/t4;)V", "getTextCompositionRange$delegate", "textCompositionRange", "M", "L1", "N", "getImeAction$delegate", "imeAction", "f0", "V1", "getSelected$delegate", "selected", "Landroidx/compose/ui/semantics/d;", "t", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/semantics/d;", "z1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/d;)V", "getCollectionInfo$delegate", "collectionInfo", "Landroidx/compose/ui/semantics/e;", "v", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/semantics/e;", "A1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/e;)V", "getCollectionItemInfo$delegate", "collectionItemInfo", "Lx0/a;", "w0", "(Landroidx/compose/ui/semantics/k0;)Lx0/a;", "l2", "(Landroidx/compose/ui/semantics/k0;Lx0/a;)V", "getToggleableState$delegate", "toggleableState", "Landroidx/compose/ui/semantics/j;", "R", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/semantics/j;", "N1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/j;)V", "getInputTextSuggestionState$delegate", "inputTextSuggestionState", "L0", "G1", "isEditable$delegate", "isEditable", "V", "P1", "getMaxTextLength$delegate", "maxTextLength", "Landroidx/compose/ui/graphics/j5;", "h0", "(Landroidx/compose/ui/semantics/k0;)Landroidx/compose/ui/graphics/j5;", "Z1", "(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/graphics/j5;)V", "getShape$delegate", "shape", "", "Landroidx/compose/ui/semantics/g;", "C", "(Landroidx/compose/ui/semantics/k0;)Ljava/util/List;", "F1", "(Landroidx/compose/ui/semantics/k0;Ljava/util/List;)V", "getCustomActions$delegate", "customActions", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1714:1\n515#1:1715\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n553#1:1715\n*E\n"})
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f35963a = {new MutablePropertyReference1Impl(h0.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new MutablePropertyReference1Impl(h0.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1), new MutablePropertyReference1Impl(h0.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new MutablePropertyReference1Impl(h0.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(h0.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1), new MutablePropertyReference1Impl(h0.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1), new MutablePropertyReference1Impl(h0.class, "fillableData", "getFillableData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/FillableData;", 1), new MutablePropertyReference1Impl(h0.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1), new MutablePropertyReference1Impl(h0.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new MutablePropertyReference1Impl(h0.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new MutablePropertyReference1Impl(h0.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(h0.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new MutablePropertyReference1Impl(h0.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new MutablePropertyReference1Impl(h0.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new MutablePropertyReference1Impl(h0.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new MutablePropertyReference1Impl(h0.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1), new MutablePropertyReference1Impl(h0.class, "textCompositionRange", "getTextCompositionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/TextRange;", 1), new MutablePropertyReference1Impl(h0.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(h0.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1), new MutablePropertyReference1Impl(h0.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1), new MutablePropertyReference1Impl(h0.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1), new MutablePropertyReference1Impl(h0.class, "inputTextSuggestionState", "getInputTextSuggestionState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/InputTextSuggestionState;", 1), new MutablePropertyReference1Impl(h0.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(h0.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new MutablePropertyReference1Impl(h0.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1), new MutablePropertyReference1Impl(h0.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1)};

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function;", "", "T", "Landroidx/compose/ui/semantics/a;", "parentValue", "childValue", "d", "(Landroidx/compose/ui/semantics/a;Landroidx/compose/ui/semantics/a;)Landroidx/compose/ui/semantics/a;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt$ActionPropertyKey$1\n*L\n1#1,1714:1\n*E\n"})
    public static final class a<T> extends Lambda implements Function2<androidx.compose.ui.semantics.a<T>, androidx.compose.ui.semantics.a<T>, androidx.compose.ui.semantics.a<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35964b = new a(2);

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.semantics.a<T> invoke(androidx.compose.ui.semantics.a<T> aVar, androidx.compose.ui.semantics.a<T> aVar2) {
            String strB;
            Function functionA;
            if (aVar == null || (strB = aVar.b()) == null) {
                strB = aVar2.b();
            }
            if (aVar == null || (functionA = aVar.a()) == null) {
                functionA = aVar2.a();
            }
            return new androidx.compose.ui.semantics.a<>(strB, functionA);
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "", "d", "(Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<List<Float>, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f35965b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0<Float> function0) {
            super(1);
            this.f35965b = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(List<Float> list) {
            boolean z10;
            Float fInvoke = this.f35965b.invoke();
            if (fInvoke == null) {
                z10 = false;
            } else {
                list.add(fInvoke);
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    static {
        f0 f0Var = f0.f35911a;
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        f0Var.getClass();
        r.f36017a.getClass();
    }

    @qd.l
    public static final androidx.compose.ui.autofill.z A(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.autofill.z> j0VarE = f0.f35911a.e();
        KProperty<Object> kProperty = f35963a[8];
        j0VarE.getClass();
        d();
        throw null;
    }

    @qd.l
    public static final p A0(@qd.l k0 k0Var) {
        j0<p> j0VarU = f0.f35911a.U();
        KProperty<Object> kProperty = f35963a[13];
        j0VarU.getClass();
        d();
        throw null;
    }

    public static final void A1(@qd.l k0 k0Var, @qd.l e eVar) {
        j0<e> j0VarB = f0.f35911a.b();
        KProperty<Object> kProperty = f35963a[25];
        j0VarB.getClass();
        k0Var.b(j0VarB, eVar);
    }

    private static Object B(k0 k0Var) {
        return f0.f35911a.e();
    }

    private static Object B0(k0 k0Var) {
        return f0.f35911a.U();
    }

    public static final void B1(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarT = f0.f35911a.t();
        KProperty<Object> kProperty = f35963a[5];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarT.getClass();
        k0Var.b(j0VarT, boolValueOf);
    }

    @qd.l
    public static final List<g> C(@qd.l k0 k0Var) {
        j0<List<g>> j0VarD = r.f36017a.d();
        KProperty<Object> kProperty = f35963a[31];
        j0VarD.getClass();
        d();
        throw null;
    }

    public static final void C0(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.k(), Unit.f107790a);
    }

    public static final void C1(@qd.l k0 k0Var, @qd.l androidx.compose.ui.autofill.x xVar) {
        j0<androidx.compose.ui.autofill.x> j0VarC = f0.f35911a.c();
        KProperty<Object> kProperty = f35963a[9];
        j0VarC.getClass();
        k0Var.b(j0VarC, xVar);
    }

    private static Object D(k0 k0Var) {
        return r.f36017a.d();
    }

    public static final void D0(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.l(), Unit.f107790a);
    }

    public static final void D1(@qd.l k0 k0Var, @qd.l String str) {
        k0Var.b(f0.f35911a.d(), CollectionsKt.l(str));
    }

    @qd.l
    public static final androidx.compose.ui.text.f E(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.text.f> j0VarG = f0.f35911a.g();
        KProperty<Object> kProperty = f35963a[19];
        j0VarG.getClass();
        d();
        throw null;
    }

    public static final void E0(@qd.l k0 k0Var, @qd.l Function1<Object, Integer> function1) {
        k0Var.b(f0.f35911a.o(), function1);
    }

    public static final void E1(@qd.l k0 k0Var, @qd.l androidx.compose.ui.autofill.z zVar) {
        j0<androidx.compose.ui.autofill.z> j0VarE = f0.f35911a.e();
        KProperty<Object> kProperty = f35963a[8];
        j0VarE.getClass();
        k0Var.b(j0VarE, zVar);
    }

    private static Object F(k0 k0Var) {
        return f0.f35911a.g();
    }

    public static final void F0(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.text.f, Boolean> function1) {
        k0Var.b(r.f36017a.j(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static final void F1(@qd.l k0 k0Var, @qd.l List<g> list) {
        j0<List<g>> j0VarD = r.f36017a.d();
        KProperty<Object> kProperty = f35963a[31];
        j0VarD.getClass();
        k0Var.b(j0VarD, list);
    }

    @qd.l
    public static final androidx.compose.ui.autofill.b0 G(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.autofill.b0> j0VarI = f0.f35911a.i();
        KProperty<Object> kProperty = f35963a[10];
        j0VarI.getClass();
        d();
        throw null;
    }

    public static /* synthetic */ void G0(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        F0(k0Var, str, function1);
    }

    public static final void G1(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarW = f0.f35911a.w();
        KProperty<Object> kProperty = f35963a[28];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarW.getClass();
        k0Var.b(j0VarW, boolValueOf);
    }

    private static Object H(k0 k0Var) {
        return f0.f35911a.i();
    }

    @Deprecated(message = "Use `hideFromAccessibility()` instead.", replaceWith = @ReplaceWith(expression = "hideFromAccessibility()", imports = {}))
    public static final void H0(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.r(), Unit.f107790a);
    }

    public static final void H1(@qd.l k0 k0Var, @qd.l androidx.compose.ui.text.f fVar) {
        j0<androidx.compose.ui.text.f> j0VarG = f0.f35911a.g();
        KProperty<Object> kProperty = f35963a[19];
        j0VarG.getClass();
        k0Var.b(j0VarG, fVar);
    }

    public static final boolean I(@qd.l k0 k0Var) {
        j0<Boolean> j0VarJ = f0.f35911a.j();
        KProperty<Object> kProperty = f35963a[4];
        j0VarJ.getClass();
        d();
        throw null;
    }

    public static final boolean I0(@qd.l k0 k0Var) {
        j0<Boolean> j0VarT = f0.f35911a.t();
        KProperty<Object> kProperty = f35963a[5];
        j0VarT.getClass();
        d();
        throw null;
    }

    public static final void I1(@qd.l k0 k0Var, @qd.l androidx.compose.ui.autofill.b0 b0Var) {
        j0<androidx.compose.ui.autofill.b0> j0VarI = f0.f35911a.i();
        KProperty<Object> kProperty = f35963a[10];
        j0VarI.getClass();
        k0Var.b(j0VarI, b0Var);
    }

    private static Object J(k0 k0Var) {
        return f0.f35911a.j();
    }

    @Deprecated(message = "Use `isTraversalGroup` instead.", replaceWith = @ReplaceWith(expression = "isTraversalGroup", imports = {}))
    public static /* synthetic */ void J0(k0 k0Var) {
    }

    public static final void J1(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarJ = f0.f35911a.j();
        KProperty<Object> kProperty = f35963a[4];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarJ.getClass();
        k0Var.b(j0VarJ, boolValueOf);
    }

    @qd.l
    public static final p K(@qd.l k0 k0Var) {
        j0<p> j0VarM = f0.f35911a.m();
        KProperty<Object> kProperty = f35963a[12];
        j0VarM.getClass();
        d();
        throw null;
    }

    private static Object K0(k0 k0Var) {
        return f0.f35911a.t();
    }

    public static final void K1(@qd.l k0 k0Var, @qd.l p pVar) {
        j0<p> j0VarM = f0.f35911a.m();
        KProperty<Object> kProperty = f35963a[12];
        j0VarM.getClass();
        k0Var.b(j0VarM, pVar);
    }

    private static Object L(k0 k0Var) {
        return f0.f35911a.m();
    }

    public static final boolean L0(@qd.l k0 k0Var) {
        j0<Boolean> j0VarW = f0.f35911a.w();
        KProperty<Object> kProperty = f35963a[28];
        j0VarW.getClass();
        d();
        throw null;
    }

    @Deprecated(message = "Pass the ImeAction to onImeAction instead.")
    public static final void L1(@qd.l k0 k0Var, int i10) {
        j0<androidx.compose.ui.text.input.t> j0VarN = f0.f35911a.n();
        KProperty<Object> kProperty = f35963a[22];
        androidx.compose.ui.text.input.t tVarJ = androidx.compose.ui.text.input.t.j(i10);
        j0VarN.getClass();
        k0Var.b(j0VarN, tVarJ);
    }

    @Deprecated(message = "Pass the ImeAction to onImeAction instead.")
    public static final int M(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.text.input.t> j0VarN = f0.f35911a.n();
        KProperty<Object> kProperty = f35963a[22];
        j0VarN.getClass();
        d();
        throw null;
    }

    private static Object M0(k0 k0Var) {
        return f0.f35911a.w();
    }

    public static final void M1(@qd.l k0 k0Var, @qd.l androidx.compose.ui.text.f fVar) {
        j0<androidx.compose.ui.text.f> j0VarP = f0.f35911a.p();
        KProperty<Object> kProperty = f35963a[18];
        j0VarP.getClass();
        k0Var.b(j0VarP, fVar);
    }

    @Deprecated(message = "Pass the ImeAction to onImeAction instead.")
    public static /* synthetic */ void N(k0 k0Var) {
    }

    public static final boolean N0(@qd.l k0 k0Var) {
        j0<Boolean> j0VarY = f0.f35911a.y();
        KProperty<Object> kProperty = f35963a[7];
        j0VarY.getClass();
        d();
        throw null;
    }

    public static final void N1(@qd.l k0 k0Var, @qd.l j jVar) {
        j0<j> j0VarQ = f0.f35911a.q();
        KProperty<Object> kProperty = f35963a[27];
        j0VarQ.getClass();
        k0Var.b(j0VarQ, jVar);
    }

    private static Object O(k0 k0Var) {
        return f0.f35911a.n();
    }

    private static Object O0(k0 k0Var) {
        return f0.f35911a.y();
    }

    public static final void O1(@qd.l k0 k0Var, int i10) {
        j0<k> j0VarC = f0.f35911a.C();
        KProperty<Object> kProperty = f35963a[3];
        k kVarC = k.c(i10);
        j0VarC.getClass();
        k0Var.b(j0VarC, kVarC);
    }

    @qd.l
    public static final androidx.compose.ui.text.f P(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.text.f> j0VarP = f0.f35911a.p();
        KProperty<Object> kProperty = f35963a[18];
        j0VarP.getClass();
        d();
        throw null;
    }

    public static final boolean P0(@qd.l k0 k0Var) {
        j0<Boolean> j0VarZ = f0.f35911a.z();
        KProperty<Object> kProperty = f35963a[17];
        j0VarZ.getClass();
        d();
        throw null;
    }

    public static final void P1(@qd.l k0 k0Var, int i10) {
        j0<Integer> j0VarD = f0.f35911a.D();
        KProperty<Object> kProperty = f35963a[29];
        Integer numValueOf = Integer.valueOf(i10);
        j0VarD.getClass();
        k0Var.b(j0VarD, numValueOf);
    }

    private static Object Q(k0 k0Var) {
        return f0.f35911a.p();
    }

    private static Object Q0(k0 k0Var) {
        return f0.f35911a.z();
    }

    public static final void Q1(@qd.l k0 k0Var, @qd.l String str) {
        j0<String> j0VarE = f0.f35911a.E();
        KProperty<Object> kProperty = f35963a[2];
        j0VarE.getClass();
        k0Var.b(j0VarE, str);
    }

    @qd.l
    public static final j R(@qd.l k0 k0Var) {
        j0<j> j0VarQ = f0.f35911a.q();
        KProperty<Object> kProperty = f35963a[27];
        j0VarQ.getClass();
        d();
        throw null;
    }

    public static final boolean R0(@qd.l k0 k0Var) {
        j0<Boolean> j0VarA = f0.f35911a.A();
        KProperty<Object> kProperty = f35963a[6];
        j0VarA.getClass();
        d();
        throw null;
    }

    public static final void R1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super Float, Boolean> function1) {
        k0Var.b(r.f36017a.B(), new androidx.compose.ui.semantics.a(str, function1));
    }

    private static Object S(k0 k0Var) {
        return f0.f35911a.q();
    }

    private static Object S0(k0 k0Var) {
        return f0.f35911a.A();
    }

    public static /* synthetic */ void S1(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        R1(k0Var, str, function1);
    }

    public static final int T(@qd.l k0 k0Var) {
        j0<k> j0VarC = f0.f35911a.C();
        KProperty<Object> kProperty = f35963a[3];
        j0VarC.getClass();
        d();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use onFillData instead", replaceWith = @ReplaceWith(expression = "onFillData", imports = {}))
    public static final void T0(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.text.f, Boolean> function1) {
        k0Var.b(r.f36017a.k(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static final void T1(@qd.l k0 k0Var, @qd.l m mVar) {
        j0<m> j0VarG = f0.f35911a.G();
        KProperty<Object> kProperty = f35963a[1];
        j0VarG.getClass();
        k0Var.b(j0VarG, mVar);
    }

    private static Object U(k0 k0Var) {
        return f0.f35911a.C();
    }

    public static /* synthetic */ void U0(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        T0(k0Var, str, function1);
    }

    public static final void U1(@qd.l k0 k0Var, int i10) {
        j0<n> j0VarH = f0.f35911a.H();
        KProperty<Object> kProperty = f35963a[14];
        n nVarJ = n.j(i10);
        j0VarH.getClass();
        k0Var.b(j0VarH, nVarJ);
    }

    public static final int V(@qd.l k0 k0Var) {
        j0<Integer> j0VarD = f0.f35911a.D();
        KProperty<Object> kProperty = f35963a[29];
        j0VarD.getClass();
        d();
        throw null;
    }

    public static final void V0(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.m(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void V1(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarJ = f0.f35911a.J();
        KProperty<Object> kProperty = f35963a[23];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarJ.getClass();
        k0Var.b(j0VarJ, boolValueOf);
    }

    private static Object W(k0 k0Var) {
        return f0.f35911a.D();
    }

    public static /* synthetic */ void W0(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        V0(k0Var, str, function0);
    }

    public static final void W1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function3<? super Integer, ? super Integer, ? super Boolean, Boolean> function3) {
        k0Var.b(r.f36017a.C(), new androidx.compose.ui.semantics.a(str, function3));
    }

    @qd.l
    public static final String X(@qd.l k0 k0Var) {
        j0<String> j0VarE = f0.f35911a.E();
        KProperty<Object> kProperty = f35963a[2];
        j0VarE.getClass();
        d();
        throw null;
    }

    public static final void X0(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.autofill.b0, Boolean> function1) {
        k0Var.b(r.f36017a.n(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static /* synthetic */ void X1(k0 k0Var, String str, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        W1(k0Var, str, function3);
    }

    private static Object Y(k0 k0Var) {
        return f0.f35911a.E();
    }

    public static /* synthetic */ void Y0(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        X0(k0Var, str, function1);
    }

    public static final void Y1(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarY = f0.f35911a.y();
        KProperty<Object> kProperty = f35963a[7];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarY.getClass();
        k0Var.b(j0VarY, boolValueOf);
    }

    @qd.l
    public static final m Z(@qd.l k0 k0Var) {
        j0<m> j0VarG = f0.f35911a.G();
        KProperty<Object> kProperty = f35963a[1];
        j0VarG.getClass();
        d();
        throw null;
    }

    public static final void Z0(@qd.l k0 k0Var, int i10, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(f0.f35911a.n(), androidx.compose.ui.text.input.t.j(i10));
        k0Var.b(r.f36017a.o(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void Z1(@qd.l k0 k0Var, @qd.l j5 j5Var) {
        j0<j5> j0VarK = f0.f35911a.K();
        KProperty<Object> kProperty = f35963a[30];
        j0VarK.getClass();
        k0Var.b(j0VarK, j5Var);
    }

    @qd.l
    public static final <T> j0<T> a(@qd.l String str) {
        return new j0<>(str, true);
    }

    private static Object a0(k0 k0Var) {
        return f0.f35911a.G();
    }

    public static /* synthetic */ void a1(k0 k0Var, int i10, String str, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        Z0(k0Var, i10, str, function0);
    }

    public static final void a2(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarZ = f0.f35911a.z();
        KProperty<Object> kProperty = f35963a[17];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarZ.getClass();
        k0Var.b(j0VarZ, boolValueOf);
    }

    @qd.l
    public static final <T> j0<T> b(@qd.l String str, @qd.l Function2<? super T, ? super T, ? extends T> function2) {
        return new j0<>(str, true, function2, null, 8, null);
    }

    public static final int b0(@qd.l k0 k0Var) {
        j0<n> j0VarH = f0.f35911a.H();
        KProperty<Object> kProperty = f35963a[14];
        j0VarH.getClass();
        d();
        throw null;
    }

    public static final void b1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.p(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void b2(@qd.l k0 k0Var, @qd.l String str) {
        j0<String> j0VarL = f0.f35911a.L();
        KProperty<Object> kProperty = f35963a[0];
        j0VarL.getClass();
        k0Var.b(j0VarL, str);
    }

    private static final <T extends Function<? extends Boolean>> j0<androidx.compose.ui.semantics.a<T>> c(String str) {
        return new j0<>(str, true, a.f35964b, null, 8, null);
    }

    private static Object c0(k0 k0Var) {
        return f0.f35911a.H();
    }

    public static /* synthetic */ void c1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        b1(k0Var, str, function0);
    }

    public static final void c2(@qd.l k0 k0Var, @qd.l String str) {
        j0<String> j0VarM = f0.f35911a.M();
        KProperty<Object> kProperty = f35963a[15];
        j0VarM.getClass();
        k0Var.b(j0VarM, str);
    }

    public static final /* synthetic */ Object d() {
        s2();
        throw null;
    }

    public static final void d0(@qd.l k0 k0Var, @qd.m String str, @qd.l Function0<Float> function0) {
        k0Var.b(r.f36017a.h(), new androidx.compose.ui.semantics.a(str, new b(function0)));
    }

    public static final void d1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.q(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void d2(@qd.l k0 k0Var, @qd.l androidx.compose.ui.text.f fVar) {
        k0Var.b(f0.f35911a.N(), CollectionsKt.l(fVar));
    }

    public static final void e(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.a(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static /* synthetic */ void e0(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        d0(k0Var, str, function0);
    }

    public static /* synthetic */ void e1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        d1(k0Var, str, function0);
    }

    public static final void e2(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.text.f, Boolean> function1) {
        k0Var.b(r.f36017a.D(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static /* synthetic */ void f(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        e(k0Var, str, function0);
    }

    public static final boolean f0(@qd.l k0 k0Var) {
        j0<Boolean> j0VarJ = f0.f35911a.J();
        KProperty<Object> kProperty = f35963a[23];
        j0VarJ.getClass();
        d();
        throw null;
    }

    public static final void f1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.r(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static /* synthetic */ void f2(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        e2(k0Var, str, function1);
    }

    public static final void g(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.b(), new androidx.compose.ui.semantics.a(str, function0));
    }

    private static Object g0(k0 k0Var) {
        return f0.f35911a.J();
    }

    public static /* synthetic */ void g1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        f1(k0Var, str, function0);
    }

    public static final void g2(@qd.l k0 k0Var, @qd.m t4 t4Var) {
        j0<t4> j0VarO = f0.f35911a.O();
        KProperty<Object> kProperty = f35963a[21];
        j0VarO.getClass();
        k0Var.b(j0VarO, t4Var);
    }

    public static /* synthetic */ void h(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        g(k0Var, str, function0);
    }

    @qd.l
    public static final j5 h0(@qd.l k0 k0Var) {
        j0<j5> j0VarK = f0.f35911a.K();
        KProperty<Object> kProperty = f35963a[30];
        j0VarK.getClass();
        d();
        throw null;
    }

    public static final void h1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.s(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void h2(@qd.l k0 k0Var, long j10) {
        j0<t4> j0VarQ = f0.f35911a.Q();
        KProperty<Object> kProperty = f35963a[20];
        t4 t4VarB = t4.b(j10);
        j0VarQ.getClass();
        k0Var.b(j0VarQ, t4VarB);
    }

    public static final void i(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.c(), new androidx.compose.ui.semantics.a(str, function0));
    }

    private static Object i0(k0 k0Var) {
        return f0.f35911a.K();
    }

    public static /* synthetic */ void i1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        h1(k0Var, str, function0);
    }

    public static final void i2(@qd.l k0 k0Var, @qd.l androidx.compose.ui.text.f fVar) {
        j0<androidx.compose.ui.text.f> j0VarR = f0.f35911a.R();
        KProperty<Object> kProperty = f35963a[16];
        j0VarR.getClass();
        k0Var.b(j0VarR, fVar);
    }

    public static /* synthetic */ void j(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        i(k0Var, str, function0);
    }

    @qd.l
    public static final String j0(@qd.l k0 k0Var) {
        j0<String> j0VarL = f0.f35911a.L();
        KProperty<Object> kProperty = f35963a[0];
        j0VarL.getClass();
        d();
        throw null;
    }

    public static final void j1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.t(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void j2(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.text.f, Boolean> function1) {
        k0Var.b(r.f36017a.E(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static final void k(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.e(), new androidx.compose.ui.semantics.a(str, function0));
    }

    private static Object k0(k0 k0Var) {
        return f0.f35911a.L();
    }

    public static /* synthetic */ void k1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        j1(k0Var, str, function0);
    }

    public static /* synthetic */ void k2(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        j2(k0Var, str, function1);
    }

    public static /* synthetic */ void l(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        k(k0Var, str, function0);
    }

    @qd.l
    public static final String l0(@qd.l k0 k0Var) {
        j0<String> j0VarM = f0.f35911a.M();
        KProperty<Object> kProperty = f35963a[15];
        j0VarM.getClass();
        d();
        throw null;
    }

    public static final void l1(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.F(), Unit.f107790a);
    }

    public static final void l2(@qd.l k0 k0Var, @qd.l x0.a aVar) {
        j0<x0.a> j0VarS = f0.f35911a.S();
        KProperty<Object> kProperty = f35963a[26];
        j0VarS.getClass();
        k0Var.b(j0VarS, aVar);
    }

    public static final void m(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.v(), Unit.f107790a);
    }

    private static Object m0(k0 k0Var) {
        return f0.f35911a.M();
    }

    public static final void m1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.u(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void m2(@qd.l k0 k0Var, boolean z10) {
        j0<Boolean> j0VarA = f0.f35911a.A();
        KProperty<Object> kProperty = f35963a[6];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarA.getClass();
        k0Var.b(j0VarA, boolValueOf);
    }

    public static final void n(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.f(), Unit.f107790a);
    }

    @qd.l
    public static final androidx.compose.ui.text.f n0(@qd.l k0 k0Var) {
        s2();
        throw null;
    }

    public static /* synthetic */ void n1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        m1(k0Var, str, function0);
    }

    public static final void n2(@qd.l k0 k0Var, float f10) {
        j0<Float> j0VarT = f0.f35911a.T();
        KProperty<Object> kProperty = f35963a[11];
        Float fValueOf = Float.valueOf(f10);
        j0VarT.getClass();
        k0Var.b(j0VarT, fValueOf);
    }

    public static final void o(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.f(), new androidx.compose.ui.semantics.a(str, function0));
    }

    @qd.m
    public static final t4 o0(@qd.l k0 k0Var) {
        j0<t4> j0VarO = f0.f35911a.O();
        KProperty<Object> kProperty = f35963a[21];
        j0VarO.getClass();
        d();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use `SemanticsPropertyReceiver.onImeAction` instead.", replaceWith = @ReplaceWith(expression = "onImeAction(imeActionType = ImeAction.Default, label = label, action = action)", imports = {"androidx.compose.ui.semantics.onImeAction", "androidx.compose.ui.text.input.ImeAction"}))
    public static final void o1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.o(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void o2(@qd.l k0 k0Var, @qd.l p pVar) {
        j0<p> j0VarU = f0.f35911a.U();
        KProperty<Object> kProperty = f35963a[13];
        j0VarU.getClass();
        k0Var.b(j0VarU, pVar);
    }

    public static /* synthetic */ void p(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        o(k0Var, str, function0);
    }

    private static Object p0(k0 k0Var) {
        return f0.f35911a.O();
    }

    public static /* synthetic */ void p1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        o1(k0Var, str, function0);
    }

    public static final void p2(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super Boolean, Boolean> function1) {
        k0Var.b(r.f36017a.F(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static final void q(@qd.l k0 k0Var, @qd.l String str) {
        k0Var.b(f0.f35911a.h(), str);
    }

    public static final void q0(@qd.l k0 k0Var, @qd.m String str, @qd.m Function1<? super List<m4>, Boolean> function1) {
        k0Var.b(r.f36017a.i(), new androidx.compose.ui.semantics.a(str, function1));
    }

    public static final void q1(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.x(), Unit.f107790a);
    }

    public static /* synthetic */ void q2(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        p2(k0Var, str, function1);
    }

    public static final void r(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.g(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static /* synthetic */ void r0(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        q0(k0Var, str, function1);
    }

    public static final void r1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function0<Boolean> function0) {
        k0Var.b(r.f36017a.x(), new androidx.compose.ui.semantics.a(str, function0));
    }

    public static final void r2(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.P(), Unit.f107790a);
    }

    public static /* synthetic */ void s(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        r(k0Var, str, function0);
    }

    public static final long s0(@qd.l k0 k0Var) {
        j0<t4> j0VarQ = f0.f35911a.Q();
        KProperty<Object> kProperty = f35963a[20];
        j0VarQ.getClass();
        d();
        throw null;
    }

    public static /* synthetic */ void s1(k0 k0Var, String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        r1(k0Var, str, function0);
    }

    private static final <T> T s2() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    @qd.l
    public static final d t(@qd.l k0 k0Var) {
        j0<d> j0VarA = f0.f35911a.a();
        KProperty<Object> kProperty = f35963a[24];
        j0VarA.getClass();
        d();
        throw null;
    }

    private static Object t0(k0 k0Var) {
        return f0.f35911a.Q();
    }

    public static final void t1(@qd.l k0 k0Var, @qd.m String str, @qd.m Function2<? super Float, ? super Float, Boolean> function2) {
        k0Var.b(r.f36017a.y(), new androidx.compose.ui.semantics.a(str, function2));
    }

    private static Object u(k0 k0Var) {
        return f0.f35911a.a();
    }

    @qd.l
    public static final androidx.compose.ui.text.f u0(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.text.f> j0VarR = f0.f35911a.R();
        KProperty<Object> kProperty = f35963a[16];
        j0VarR.getClass();
        d();
        throw null;
    }

    public static /* synthetic */ void u1(k0 k0Var, String str, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        t1(k0Var, str, function2);
    }

    @qd.l
    public static final e v(@qd.l k0 k0Var) {
        j0<e> j0VarB = f0.f35911a.b();
        KProperty<Object> kProperty = f35963a[25];
        j0VarB.getClass();
        d();
        throw null;
    }

    private static Object v0(k0 k0Var) {
        return f0.f35911a.R();
    }

    public static final void v1(@qd.l k0 k0Var, @qd.l Function2<? super o0.g, ? super Continuation<? super o0.g>, ? extends Object> function2) {
        k0Var.b(r.f36017a.z(), function2);
    }

    private static Object w(k0 k0Var) {
        return f0.f35911a.b();
    }

    @qd.l
    public static final x0.a w0(@qd.l k0 k0Var) {
        j0<x0.a> j0VarS = f0.f35911a.S();
        KProperty<Object> kProperty = f35963a[26];
        j0VarS.getClass();
        d();
        throw null;
    }

    public static final void w1(@qd.l k0 k0Var, @qd.m String str, @qd.l Function1<? super Integer, Boolean> function1) {
        k0Var.b(r.f36017a.A(), new androidx.compose.ui.semantics.a(str, function1));
    }

    @qd.l
    public static final androidx.compose.ui.autofill.x x(@qd.l k0 k0Var) {
        j0<androidx.compose.ui.autofill.x> j0VarC = f0.f35911a.c();
        KProperty<Object> kProperty = f35963a[9];
        j0VarC.getClass();
        d();
        throw null;
    }

    private static Object x0(k0 k0Var) {
        return f0.f35911a.S();
    }

    public static /* synthetic */ void x1(k0 k0Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        w1(k0Var, str, function1);
    }

    private static Object y(k0 k0Var) {
        return f0.f35911a.c();
    }

    public static final float y0(@qd.l k0 k0Var) {
        j0<Float> j0VarT = f0.f35911a.T();
        KProperty<Object> kProperty = f35963a[11];
        j0VarT.getClass();
        d();
        throw null;
    }

    public static final void y1(@qd.l k0 k0Var) {
        k0Var.b(f0.f35911a.I(), Unit.f107790a);
    }

    @qd.l
    public static final String z(@qd.l k0 k0Var) {
        s2();
        throw null;
    }

    private static Object z0(k0 k0Var) {
        return f0.f35911a.T();
    }

    public static final void z1(@qd.l k0 k0Var, @qd.l d dVar) {
        j0<d> j0VarA = f0.f35911a.a();
        KProperty<Object> kProperty = f35963a[24];
        j0VarA.getClass();
        k0Var.b(j0VarA, dVar);
    }
}