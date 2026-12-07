package androidx.compose.foundation.pager;

import androidx.camera.camera2.internal.o3;
import androidx.compose.foundation.gestures.b5;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.d5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.z3;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.lazy.layout.h3;
import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.foundation.pager.e1;
import androidx.compose.foundation.z4;
import androidx.compose.foundation.z5;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.a3;
import androidx.compose.ui.layout.b3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PagerState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0004·\u0001»\u0001\b'\u0018\u00002\u00020\u0001B)\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J\"\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00022\b\b\u0003\u0010'\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b(\u0010)J#\u0010+\u001a\u00020\u0010*\u00020*2\u0006\u0010&\u001a\u00020\u00022\b\b\u0003\u0010'\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u0010*\u00020*2\u0006\u0010-\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u001aH\u0000¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00102\b\b\u0001\u0010&\u001a\u00020\u00022\b\b\u0003\u0010'\u001a\u00020\u0004¢\u0006\u0004\b4\u0010\nJ2\u00107\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00022\b\b\u0003\u0010'\u001a\u00020\u00042\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u000405H\u0086@¢\u0006\u0004\b7\u00108JA\u0010@\u001a\u00020\u00102\u0006\u0010:\u001a\u0002092'\u0010?\u001a#\b\u0001\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100<\u0012\u0006\u0012\u0004\u0018\u00010=0;¢\u0006\u0002\b>H\u0096@¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\rJ)\u0010E\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u001a2\b\b\u0002\u0010D\u001a\u00020\u001aH\u0000¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u001aH\u0000¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\bI\u0010JJ!\u0010M\u001a\u00020\u00022\u0006\u0010L\u001a\u00020K2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\bM\u0010NR$\u0010S\u001a\u00020\u001a2\u0006\u0010O\u001a\u00020\u001a8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010HR(\u0010W\u001a\u0004\u0018\u00010\u00132\b\u0010O\u001a\u0004\u0018\u00010\u00138\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bB\u0010T\u001a\u0004\bU\u0010VR+\u0010_\u001a\u00020X2\u0006\u0010Y\u001a\u00020X8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010g\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010\u000fR$\u0010j\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bh\u0010e\u001a\u0004\bi\u0010\u000fR\"\u0010p\u001a\u00020k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010\\\"\u0004\bo\u0010^R\"\u0010t\u001a\u00020k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bq\u0010m\u001a\u0004\br\u0010\\\"\u0004\bs\u0010^R\u0016\u0010v\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010!R\u0016\u0010x\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010!R\u0014\u0010{\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR$\u0010~\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b|\u0010e\u001a\u0004\b}\u0010\u000fR\u0017\u0010\u0080\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010eR'\u0010\u0085\u0001\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0081\u0001\u0010Q\u001a\u0005\b\u0082\u0001\u0010H\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010eR\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010QR\u001f\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010ZR*\u0010\u0098\u0001\u001a\u00030\u0091\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R'\u0010\u009d\u0001\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0099\u0001\u0010e\u001a\u0005\b\u009a\u0001\u0010\u000f\"\u0006\b\u009b\u0001\u0010\u009c\u0001R \u0010£\u0001\u001a\u00030\u009e\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R1\u0010¨\u0001\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0005\b¦\u0001\u0010\u000f\"\u0006\b§\u0001\u0010\u009c\u0001R1\u0010¬\u0001\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b©\u0001\u0010¥\u0001\u001a\u0005\bª\u0001\u0010\u000f\"\u0006\b«\u0001\u0010\u009c\u0001R\u001e\u0010¯\u0001\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b7\u0010\u00ad\u0001\u001a\u0005\b®\u0001\u0010\u000fR\u001e\u0010-\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b°\u0001\u0010\u00ad\u0001\u001a\u0005\b±\u0001\u0010\u000fR\u001f\u0010¶\u0001\u001a\u00030²\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bE\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010º\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0017\u0010½\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¼\u0001R \u0010Ã\u0001\u001a\u00030¾\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u001e\u0010Ç\u0001\u001a\u00030Ä\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b$\u0010Å\u0001\u001a\u0005\bm\u0010Æ\u0001R\u001e\u0010Ë\u0001\u001a\u00030È\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u000e\u0010É\u0001\u001a\u0005\be\u0010Ê\u0001R6\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ì\u00012\t\u0010Y\u001a\u0005\u0018\u00010Ì\u00018@@BX\u0080\u008e\u0002¢\u0006\u0016\n\u0004\b!\u0010Z\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R\u001f\u0010Ö\u0001\u001a\u00030Ò\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u0017\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R&\u0010Ú\u0001\u001a\u00030×\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bU\u0010m\u001a\u0005\bØ\u0001\u0010\\\"\u0005\bÙ\u0001\u0010^R\u001f\u0010ß\u0001\u001a\u00030Û\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\be\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u001e\u0010ã\u0001\u001a\u00030à\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0004\bm\u0010Z\u001a\u0006\bá\u0001\u0010â\u0001R\u001f\u0010å\u0001\u001a\u00030à\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bÁ\u0001\u0010Z\u001a\u0006\bä\u0001\u0010â\u0001R/\u0010è\u0001\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bæ\u0001\u0010Z\u001a\u0004\bl\u0010H\"\u0006\bç\u0001\u0010\u0084\u0001R/\u0010ë\u0001\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\bé\u0001\u0010Z\u001a\u0004\b|\u0010H\"\u0006\bê\u0001\u0010\u0084\u0001R\u001d\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u008e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010ZR\u001c\u0010í\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u008e\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010ZR\u0016\u0010ï\u0001\u001a\u00020\u00028&X¦\u0004¢\u0006\u0007\u001a\u0005\bî\u0001\u0010\u000fR\u0016\u0010ñ\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bð\u0001\u0010\u000fR\u0014\u0010ô\u0001\u001a\u00020\u001d8F¢\u0006\b\u001a\u0006\bò\u0001\u0010ó\u0001R\u0016\u0010ö\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bõ\u0001\u0010\u000fR\u0016\u0010ø\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b÷\u0001\u0010\u000fR\u0016\u0010ú\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bù\u0001\u0010\u000fR\u0017\u0010ý\u0001\u001a\u00020\u00048@X\u0080\u0004¢\u0006\b\u001a\u0006\bû\u0001\u0010ü\u0001R\u0015\u0010\u0081\u0002\u001a\u00030þ\u00018F¢\u0006\b\u001a\u0006\bÿ\u0001\u0010\u0080\u0002R\u0012\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010\u000fR\u0013\u0010\u0005\u001a\u00020\u00048G¢\u0006\b\u001a\u0006\bé\u0001\u0010ü\u0001R \u0010\u0086\u0002\u001a\u00030\u0082\u00028@X\u0080\u0084\u0002¢\u0006\u000f\u001a\u0005\bQ\u0010\u0083\u0002*\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0015\u0010\u0087\u0002\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010HR\u0015\u0010\u0088\u0002\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010HR\u0015\u0010\u0089\u0002\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010HR\u001a\u0010\u008c\u0002\u001a\u0005\u0018\u00010\u008a\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u008b\u0002¨\u0006\u008d\u0002"}, d2 = {"Landroidx/compose/foundation/pager/o1;", "Landroidx/compose/foundation/gestures/b5;", "", "currentPage", "", "currentPageOffsetFraction", "Landroidx/compose/foundation/lazy/layout/h3;", "prefetchScheduler", "<init>", "(IFLandroidx/compose/foundation/lazy/layout/h3;)V", "(IF)V", "delta", "z0", "(F)F", "E", "()I", "", "B", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/pager/z0;", "result", "W0", "(Landroidx/compose/foundation/pager/z0;)V", "G", "(I)I", "scrollDelta", "", "u0", "(F)Z", "Landroidx/compose/foundation/pager/l0;", "info", "y0", "(FLandroidx/compose/foundation/pager/l0;)V", "F", "(Landroidx/compose/foundation/pager/l0;)V", "forward", "D", "(ZLandroidx/compose/foundation/pager/l0;)I", "page", "pageOffsetFraction", "E0", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/d4;", "X0", "(Landroidx/compose/foundation/gestures/d4;IF)V", "targetPage", "Z0", "(Landroidx/compose/foundation/gestures/d4;I)V", "offsetFraction", "forceRemeasure", "U0", "(IFZ)V", "B0", "Landroidx/compose/animation/core/n;", "animationSpec", "x", "(IFLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "isLookingAhead", "visibleItemsStayedTheSame", "z", "(Landroidx/compose/foundation/pager/z0;ZZ)V", "v0", "()Z", "c0", "(I)F", "Landroidx/compose/foundation/pager/q0;", "itemProvider", "w0", "(Landroidx/compose/foundation/pager/q0;I)I", "value", "a", "Z", "Q", "hasLookaheadOccurred", "Landroidx/compose/foundation/pager/z0;", "H", "()Landroidx/compose/foundation/pager/z0;", "approachLayoutInfo", "Lo0/g;", "<set-?>", "Landroidx/compose/runtime/e5;", "t0", "()J", "S0", "(J)V", "upDownDifference", "Landroidx/compose/foundation/pager/c1;", "d", "Landroidx/compose/foundation/pager/c1;", "scrollPosition", "e", "I", "O", "firstVisiblePage", "f", "P", "firstVisiblePageOffset", "", "g", "J", "W", "L0", "maxScrollOffset", "h", "Y", "M0", "minScrollOffset", "i", "accumulator", "j", "previousPassDelta", "k", "Landroidx/compose/foundation/gestures/b5;", "scrollableState", "l", "V", "layoutWithMeasurement", "m", "layoutWithoutMeasurement", "n", "l0", "N0", "(Z)V", "prefetchingEnabled", "o", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/t1$b;", "p", "Landroidx/compose/foundation/lazy/layout/t1$b;", "currentPrefetchHandle", "q", "wasPrefetchingForward", "Landroidx/compose/runtime/e5;", "r", "pagerLayoutInfoState", "Landroidx/compose/ui/unit/e;", "s", "Landroidx/compose/ui/unit/e;", "N", "()Landroidx/compose/ui/unit/e;", "J0", "(Landroidx/compose/ui/unit/e;)V", "density", "t", "T", "K0", "(I)V", "latestPageSizeWithSpacing", "Landroidx/compose/foundation/interaction/j;", "u", "Landroidx/compose/foundation/interaction/j;", "S", "()Landroidx/compose/foundation/interaction/j;", "internalInteractionSource", "v", "Landroidx/compose/runtime/c5;", "n0", "P0", "programmaticScrollTargetPage", "w", "r0", "R0", "settledPageState", "Landroidx/compose/runtime/d9;", "q0", "settledPage", "y", "s0", "Landroidx/compose/foundation/lazy/layout/t1;", "Landroidx/compose/foundation/lazy/layout/t1;", "k0", "()Landroidx/compose/foundation/lazy/layout/t1;", "prefetchState", "androidx/compose/foundation/pager/o1$d", "A", "Landroidx/compose/foundation/pager/o1$d;", "pagerCacheWindow", "androidx/compose/foundation/pager/o1$a", "Landroidx/compose/foundation/pager/o1$a;", "_scrollIndicatorState", "Landroidx/compose/foundation/pager/u;", "C", "Landroidx/compose/foundation/pager/u;", "K", "()Landroidx/compose/foundation/pager/u;", "cacheWindowLogic", "Landroidx/compose/foundation/lazy/layout/u;", "Landroidx/compose/foundation/lazy/layout/u;", "()Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/e;", "Landroidx/compose/foundation/lazy/layout/e;", "()Landroidx/compose/foundation/lazy/layout/e;", "awaitLayoutModifier", "Landroidx/compose/ui/layout/a3;", "o0", "()Landroidx/compose/ui/layout/a3;", "Q0", "(Landroidx/compose/ui/layout/a3;)V", "remeasurement", "Landroidx/compose/ui/layout/b3;", "Landroidx/compose/ui/layout/b3;", "p0", "()Landroidx/compose/ui/layout/b3;", "remeasurementModifier", "Landroidx/compose/ui/unit/c;", "m0", "O0", "premeasureConstraints", "Landroidx/compose/foundation/lazy/layout/s1;", "Landroidx/compose/foundation/lazy/layout/s1;", "h0", "()Landroidx/compose/foundation/lazy/layout/s1;", "pinnedPages", "Landroidx/compose/foundation/lazy/layout/a3;", "i0", "()Landroidx/compose/runtime/e5;", "placementScopeInvalidator", "X", "measurementScopeInvalidator", "L", "I0", "canScrollForward", "M", "H0", "canScrollBackward", "isLastScrollForwardState", "isLastScrollBackwardState", "d0", "pageCount", "b0", "numMeasurePasses", "U", "()Landroidx/compose/foundation/pager/l0;", "layoutInfo", "g0", "pageSpacing", "e0", "pageSize", "f0", "pageSizeWithSpacing", "j0", "()F", "positionThresholdFraction", "Landroidx/compose/foundation/interaction/h;", "R", "()Landroidx/compose/foundation/interaction/h;", "interactionSource", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation$delegate", "(Landroidx/compose/foundation/pager/o1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "lastScrolledForward", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1069:1\n97#2,4:1070\n97#2,4:1102\n97#2,4:1143\n85#3:1074\n117#3,2:1075\n85#3:1095\n85#3:1096\n85#3:1098\n117#3,2:1099\n85#3:1101\n85#3:1106\n117#3,2:1107\n85#3:1109\n117#3,2:1110\n972#4,4:1077\n972#4,4:1081\n972#4,4:1085\n972#4,4:1112\n972#4,4:1116\n972#4,4:1121\n78#5:1089\n111#5,2:1090\n78#5:1092\n111#5,2:1093\n128#6:1097\n1#7:1120\n614#8,7:1125\n614#8,7:1147\n614#8,7:1154\n69#9:1132\n65#9:1135\n65#9:1138\n69#9:1141\n70#10:1133\n60#10:1136\n60#10:1139\n70#10:1142\n23#11:1134\n23#11:1137\n23#11:1140\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState\n*L\n184#1:1070,4\n664#1:1102,4\n902#1:1143,4\n191#1:1074\n191#1:1075,2\n407#1:1095\n425#1:1096\n515#1:1098\n515#1:1099,2\n532#1:1101\n707#1:1106\n707#1:1107,2\n710#1:1109\n710#1:1110,2\n225#1:1077,4\n282#1:1081,4\n292#1:1085,4\n741#1:1112,4\n745#1:1116,4\n770#1:1121,4\n393#1:1089\n393#1:1090,2\n395#1:1092\n395#1:1093,2\n497#1:1097\n775#1:1125,7\n915#1:1147,7\n465#1:1154,7\n799#1:1132\n801#1:1135\n805#1:1138\n805#1:1141\n799#1:1133\n801#1:1136\n805#1:1139\n805#1:1142\n799#1:1134\n801#1:1137\n805#1:1140\n*E\n"})
public abstract class o1 implements b5 {
    public static final int P = 0;

    @qd.l
    private final d A;

    @qd.l
    private final a B;

    @qd.l
    private final u C;

    @qd.l
    private final androidx.compose.foundation.lazy.layout.u D;

    @qd.l
    private final androidx.compose.foundation.lazy.layout.e E;

    @qd.l
    private final e5 F;

    @qd.l
    private final b3 G;
    private long H;

    @qd.l
    private final androidx.compose.foundation.lazy.layout.s1 I;

    @qd.l
    private final e5<Unit> J;

    @qd.l
    private final e5<Unit> K;

    @qd.l
    private final e5 L;

    @qd.l
    private final e5 M;

    @qd.l
    private final e5<Boolean> N;

    @qd.l
    private final e5<Boolean> O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private z0 f12502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f12503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final c1 f12504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f12507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f12509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f12510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final b5 f12511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f12514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12515o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private t1.b f12516p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12517q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private e5<z0> f12518r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f12519s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12520t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f12521u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final c5 f12522v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final c5 f12523w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final d9 f12524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final d9 f12525y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.t1 f12526z;

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"androidx/compose/foundation/pager/o1$a", "Landroidx/compose/foundation/z5;", "", "b", "()I", "scrollOffset", "d", "contentSize", "c", "viewportSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements z5 {
        a() {
        }

        @Override // androidx.compose.foundation.z5
        public int b() {
            return o1.this.E();
        }

        @Override // androidx.compose.foundation.z5
        public int c() {
            return m0.b(o1.this.U());
        }

        @Override // androidx.compose.foundation.z5
        public int d() {
            return m0.a(o1.this.U(), o1.this.d0());
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0}, l = {663, 670}, m = "animateScrollToPage", n = {"animationSpec", "page", "pageOffsetFraction"}, s = {"L$0", "I$0", "F$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f12529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f12531d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12533f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f12531d = obj;
            this.f12533f |= Integer.MIN_VALUE;
            return o1.this.x(0, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$animateScrollToPage$3", f = "PagerState.kt", i = {}, l = {672}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f12535b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f12538e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f12539f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10, float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12537d = i10;
            this.f12538e = f10;
            this.f12539f = nVar;
        }

        public static Unit j(o1 o1Var, d4 d4Var, int i10) {
            o1Var.Z0(d4Var, i10);
            return Unit.f107790a;
        }

        private static final Unit n(o1 o1Var, d4 d4Var, int i10) {
            o1Var.Z0(d4Var, i10);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = o1.this.new c(this.f12537d, this.f12538e, this.f12539f, continuation);
            cVar.f12535b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12534a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d4 d4Var = (d4) this.f12535b;
                final o1 o1Var = o1.this;
                e1.a aVar = new e1.a(d4Var, o1Var);
                int i11 = this.f12537d;
                float f10 = this.f12538e;
                androidx.compose.animation.core.n<Float> nVar = this.f12539f;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.pager.p1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        o1Var.Z0((d4) obj2, ((Integer) obj3).intValue());
                        return Unit.f107790a;
                    }
                };
                this.f12534a = 1;
                if (s1.h(aVar, i11, f10, nVar, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((c) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/foundation/pager/o1$d", "Landroidx/compose/foundation/lazy/layout/b0;", "Landroidx/compose/ui/unit/e;", "", "viewport", "b", "(Landroidx/compose/ui/unit/e;I)I", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements androidx.compose.foundation.lazy.layout.b0 {
        d() {
        }

        @Override // androidx.compose.foundation.lazy.layout.b0
        public int a(androidx.compose.ui.unit.e eVar, int i10) {
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.b0
        public int b(androidx.compose.ui.unit.e eVar, int i10) {
            return o1.this.T();
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/pager/o1$e", "Landroidx/compose/ui/layout/b3;", "Landroidx/compose/ui/layout/a3;", "remeasurement", "", "t8", "(Landroidx/compose/ui/layout/a3;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements b3 {
        e() {
        }

        @Override // androidx.compose.ui.layout.b3
        public void t8(a3 a3Var) {
            o1.this.Q0(a3Var);
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", f = "PagerState.kt", i = {}, l = {634}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12542a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o1.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12542a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o1 o1Var = o1.this;
                this.f12542a = 1;
                if (z3.j(o1Var, null, this, 1, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState", f = "PagerState.kt", i = {0, 0, 0, 1}, l = {691, 696}, m = "scroll$suspendImpl", n = {"$this", "scrollPriority", "block", "$this"}, s = {"L$0", "L$1", "L$2", "L$0"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f12545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f12547d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12549f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f12547d = obj;
            this.f12549f |= Integer.MIN_VALUE;
            return o1.D0(o1.this, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", i = {}, l = {551}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n+ 2 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1069:1\n972#2,4:1070\n97#3,4:1074\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerState$scrollToPage$2\n*L\n550#1:1070,4\n552#1:1074,4\n*E\n"})
    static final class h extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12550a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f12552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12553d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(float f10, int i10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f12552c = f10;
            this.f12553d = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o1.this.new h(this.f12552c, this.f12553d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12550a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o1 o1Var = o1.this;
                this.f12550a = 1;
                if (o1Var.B(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            float f10 = this.f12552c;
            double d10 = f10;
            boolean z10 = false;
            if (-0.5d <= d10 && d10 <= 0.5d) {
                z10 = true;
            }
            if (!z10) {
                androidx.compose.foundation.internal.g.g("pageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5");
            }
            o1.this.U0(o1.this.G(this.f12553d), this.f12552c, true);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((h) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public o1() {
        this(0, 0.0f, null, 7, null);
    }

    public static /* synthetic */ void A(o1 o1Var, z0 z0Var, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        o1Var.z(z0Var, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(o1 o1Var, z2 z2Var) {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            z2Var.d(o1Var.f12505e);
            return Unit.f107790a;
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(Continuation<? super Unit> continuation) {
        if (this.f12518r.getValue() != s1.p()) {
            return Unit.f107790a;
        }
        Object objL = this.E.l(continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f107790a;
    }

    private static final int C(o1 o1Var) {
        return o1Var.d0();
    }

    public static /* synthetic */ void C0(o1 o1Var, int i10, float f10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestScrollToPage");
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        o1Var.B0(i10, f10);
    }

    private final int D(boolean z10, l0 l0Var) {
        if (!z10) {
            return (((p) CollectionsKt.G2(l0Var.X())).getIndex() - l0Var.Z()) - 1;
        }
        int iZ = l0Var.Z() + 1;
        if (iZ < 0) {
            return Integer.MAX_VALUE;
        }
        return ((p) CollectionsKt.u3(l0Var.X())).getIndex() + iZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r8.c(r6, r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object D0(o1 o1Var, z4 z4Var, Function2<? super d4, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f12549f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f12549f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = o1Var.new g(continuation);
            }
        }
        Object obj = gVar.f12547d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f12549f;
        if (i11 == 0) {
            ResultKt.n(obj);
            gVar.f12544a = o1Var;
            gVar.f12545b = z4Var;
            gVar.f12546c = function2;
            gVar.f12549f = 1;
            if (o1Var.B(gVar) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o1Var = (o1) gVar.f12544a;
            ResultKt.n(obj);
            o1Var.P0(-1);
            return Unit.f107790a;
        }
        function2 = (Function2) gVar.f12546c;
        z4Var = (z4) gVar.f12545b;
        o1Var = (o1) gVar.f12544a;
        ResultKt.n(obj);
        if (!o1Var.a()) {
            o1Var.R0(o1Var.f12504d.b());
        }
        b5 b5Var = o1Var.f12511k;
        gVar.f12544a = o1Var;
        gVar.f12545b = null;
        gVar.f12546c = null;
        gVar.f12549f = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E() {
        long jF0 = (((long) f0()) * ((long) this.f12505e)) + ((long) this.f12506f);
        if (jF0 > 2147483647L) {
            jF0 = 2147483647L;
        }
        return (int) jF0;
    }

    private final void F(l0 l0Var) {
        if (this.f12515o == -1 || l0Var.X().isEmpty()) {
            return;
        }
        if (this.f12515o != D(this.f12517q, l0Var)) {
            this.f12515o = -1;
            t1.b bVar = this.f12516p;
            if (bVar != null) {
                bVar.cancel();
            }
            this.f12516p = null;
        }
    }

    public static /* synthetic */ Object F0(o1 o1Var, int i10, float f10, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        return o1Var.E0(i10, f10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int G(int i10) {
        if (d0() > 0) {
            return RangesKt.I(i10, 0, d0() - 1);
        }
        return 0;
    }

    private static final float G0(o1 o1Var, float f10) {
        return o1Var.z0(f10);
    }

    private final void H0(boolean z10) {
        this.M.setValue(Boolean.valueOf(z10));
    }

    private final void I0(boolean z10) {
        this.L.setValue(Boolean.valueOf(z10));
    }

    private final void P0(int i10) {
        this.f12522v.o(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(a3 a3Var) {
        this.F.setValue(a3Var);
    }

    private final void R0(int i10) {
        this.f12523w.o(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int T0(o1 o1Var) {
        return o1Var.a() ? o1Var.f12523w.h() : o1Var.f12504d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int V0(o1 o1Var) {
        return o1Var.G(!o1Var.a() ? o1Var.f12504d.b() : o1Var.f12522v.h() != -1 ? o1Var.f12522v.h() : Math.abs(o1Var.f12504d.c()) >= Math.abs(o1Var.j0()) ? o1Var.k() ? o1Var.f12505e + 1 : o1Var.f12505e : o1Var.f12504d.b());
    }

    private final void W0(z0 z0Var) {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (!this.f12514n) {
                aVar.z(mVarG, mVarM, function1L);
                return;
            }
            if (z0Var.Z() >= d0()) {
                aVar.z(mVarG, mVarM, function1L);
                return;
            }
            if (Math.abs(this.f12510j) <= 0.5f) {
                aVar.z(mVarG, mVarM, function1L);
                return;
            }
            if (!u0(this.f12510j)) {
                aVar.z(mVarG, mVarM, function1L);
                return;
            }
            if (k2.f9694f) {
                this.C.N(this.f12510j, z0Var);
            } else {
                y0(this.f12510j, z0Var);
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    public static void Y0(o1 o1Var, d4 d4Var, int i10, float f10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCurrentPage");
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        o1Var.U0(i10, f10, true);
    }

    private static Object a0(o1 o1Var) {
        return o1Var.f12504d.d();
    }

    private final int n0() {
        return this.f12522v.h();
    }

    public static int o(o1 o1Var) {
        return o1Var.d0();
    }

    public static float p(o1 o1Var, float f10) {
        return o1Var.z0(f10);
    }

    private final int r0() {
        return this.f12523w.h();
    }

    private final boolean u0(float f10) {
        if (U().a() == u3.Vertical) {
            if (Math.signum(f10) == Math.signum(-Float.intBitsToFloat((int) (t0() & 4294967295L)))) {
                return true;
            }
        } else if (Math.signum(f10) == Math.signum(-Float.intBitsToFloat((int) (t0() >> 32)))) {
            return true;
        }
        return v0();
    }

    public static int x0(o1 o1Var, q0 q0Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: matchScrollPositionWithKey");
        }
        if ((i11 & 2) != 0) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                int iB = o1Var.f12504d.b();
                aVar.z(mVarG, mVarM, function1L);
                i10 = iB;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
        return o1Var.f12504d.f(q0Var, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object y(o1 o1Var, int i10, float f10, androidx.compose.animation.core.n nVar, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            nVar = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        }
        return o1Var.x(i10, f10, nVar, continuation);
    }

    private final void y0(float f10, l0 l0Var) {
        t1.b bVar;
        t1.b bVar2;
        t1.b bVar3;
        if (this.f12514n && !l0Var.X().isEmpty()) {
            boolean z10 = f10 > 0.0f;
            int iD = D(z10, l0Var);
            if (iD < 0 || iD >= d0()) {
                return;
            }
            if (iD != this.f12515o) {
                if (this.f12517q != z10 && (bVar3 = this.f12516p) != null) {
                    bVar3.cancel();
                }
                this.f12517q = z10;
                this.f12515o = iD;
                this.f12516p = androidx.compose.foundation.lazy.layout.t1.n(this.f12526z, iD, this.H, null, 4, null);
            }
            if (z10) {
                if ((((p) CollectionsKt.u3(l0Var.X())).b() + (l0Var.Y() + l0Var.U())) - l0Var.f() >= f10 || (bVar2 = this.f12516p) == null) {
                    return;
                }
                bVar2.c();
                return;
            }
            if (l0Var.e() - ((p) CollectionsKt.G2(l0Var.X())).b() >= (-f10) || (bVar = this.f12516p) == null) {
                return;
            }
            bVar.c();
        }
    }

    private final float z0(float f10) {
        z0 z0Var;
        long jA = d1.a(this);
        float f11 = this.f12509i + f10;
        long jN0 = MathKt.N0(f11);
        this.f12509i = f11 - jN0;
        if (Math.abs(f10) < 1.0E-4f) {
            return f10;
        }
        long j10 = jA + jN0;
        long jK = RangesKt.K(j10, this.f12508h, this.f12507g);
        boolean z10 = j10 != jK;
        long j11 = jK - jA;
        float f12 = j11;
        this.f12510j = f12;
        if (Math.abs(j11) != 0) {
            this.N.setValue(Boolean.valueOf(f12 > 0.0f));
            this.O.setValue(Boolean.valueOf(f12 < 0.0f));
        }
        int i10 = (int) j11;
        int i11 = -i10;
        z0 z0VarD = this.f12518r.getValue().d(i11);
        if (z0VarD != null && (z0Var = this.f12502b) != null) {
            z0 z0VarD2 = z0Var.d(i11);
            if (z0VarD2 != null) {
                this.f12502b = z0VarD2;
            } else {
                z0VarD = null;
            }
        }
        if (z0VarD != null) {
            z(z0VarD, this.f12501a, true);
            androidx.compose.foundation.lazy.layout.a3.h(this.J);
            this.f12513m++;
        } else {
            this.f12504d.a(i10);
            a3 a3VarO0 = o0();
            if (a3VarO0 != null) {
                a3VarO0.j();
            }
            this.f12512l++;
        }
        return (z10 ? Long.valueOf(j11) : Float.valueOf(f10)).floatValue();
    }

    public final void B0(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10) {
        if (a()) {
            kotlinx.coroutines.k.f(this.f12518r.getValue().l(), null, null, new f(null), 3, null);
        }
        U0(i10, f10, false);
    }

    @qd.m
    public final Object E0(int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objI = b5.i(this, null, new h(f10, i10, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @qd.m
    public final z0 H() {
        return this.f12502b;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.e I() {
        return this.E;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.u J() {
        return this.D;
    }

    public final void J0(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f12519s = eVar;
    }

    @qd.l
    public final u K() {
        return this.C;
    }

    public final void K0(int i10) {
        this.f12520t = i10;
    }

    public final int L() {
        return this.f12504d.b();
    }

    public final void L0(long j10) {
        this.f12507g = j10;
    }

    @d0.b
    public final float M() {
        return this.f12504d.c();
    }

    public final void M0(long j10) {
        this.f12508h = j10;
    }

    @qd.l
    public final androidx.compose.ui.unit.e N() {
        return this.f12519s;
    }

    public final void N0(boolean z10) {
        this.f12514n = z10;
    }

    public final int O() {
        return this.f12505e;
    }

    public final void O0(long j10) {
        this.H = j10;
    }

    public final int P() {
        return this.f12506f;
    }

    public final boolean Q() {
        return this.f12501a;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h R() {
        return this.f12521u;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j S() {
        return this.f12521u;
    }

    public final void S0(long j10) {
        this.f12503c.setValue(o0.g.d(j10));
    }

    public final int T() {
        return this.f12520t;
    }

    @qd.l
    public final l0 U() {
        return this.f12518r.getValue();
    }

    public final void U0(int i10, float f10, boolean z10) {
        if (this.f12504d.b() != i10 || this.f12504d.c() != f10) {
            this.C.E();
        }
        this.f12504d.g(i10, f10);
        if (!z10) {
            androidx.compose.foundation.lazy.layout.a3.h(this.K);
            return;
        }
        a3 a3VarO0 = o0();
        if (a3VarO0 != null) {
            a3VarO0.j();
        }
    }

    public final int V() {
        return this.f12512l;
    }

    public final long W() {
        return this.f12507g;
    }

    @qd.l
    public final e5<Unit> X() {
        return this.K;
    }

    public final void X0(@qd.l d4 d4Var, int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10) {
        U0(i10, f10, true);
    }

    public final long Y() {
        return this.f12508h;
    }

    @qd.l
    public final IntRange Z() {
        return this.f12504d.d().getValue();
    }

    public final void Z0(@qd.l d4 d4Var, int i10) {
        P0(G(i10));
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean a() {
        return this.f12511k.a();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public float b(float f10) {
        return this.f12511k.b(f10);
    }

    public final int b0() {
        return this.f12512l + this.f12513m;
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public Object c(@qd.l z4 z4Var, @qd.l Function2<? super d4, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        return D0(this, z4Var, function2, continuation);
    }

    public final float c0(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= d0()) {
            z10 = true;
        }
        if (!z10) {
            StringBuilder sbA = o3.a("page ", i10, " is not within the range 0 to ");
            sbA.append(d0());
            androidx.compose.foundation.internal.g.g(sbA.toString());
        }
        return (i10 - this.f12504d.b()) - this.f12504d.c();
    }

    public abstract int d0();

    public final int e0() {
        return this.f12518r.getValue().U();
    }

    public final int f0() {
        return g0() + e0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public final boolean g() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    public final int g0() {
        return this.f12518r.getValue().Y();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean h() {
        return this.O.getValue().booleanValue();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.s1 h0() {
        return this.I;
    }

    @qd.l
    public final e5<Unit> i0() {
        return this.J;
    }

    public final float j0() {
        return Math.min(this.f12519s.va(s1.o()), e0() / 2.0f) / e0();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean k() {
        return this.N.getValue().booleanValue();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.t1 k0() {
        return this.f12526z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public final boolean l() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    public final boolean l0() {
        return this.f12514n;
    }

    public final long m0() {
        return this.H;
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public z5 n() {
        return this.B;
    }

    @qd.m
    public final a3 o0() {
        return (a3) this.F.getValue();
    }

    @qd.l
    public final b3 p0() {
        return this.G;
    }

    public final int q0() {
        return ((Number) this.f12524x.getValue()).intValue();
    }

    public final int s0() {
        return ((Number) this.f12525y.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long t0() {
        return ((o0.g) this.f12503c.getValue()).B();
    }

    public final boolean v0() {
        return ((int) Float.intBitsToFloat((int) (t0() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (t0() & 4294967295L))) == 0;
    }

    public final int w0(@qd.l q0 q0Var, int i10) {
        return this.f12504d.f(q0Var, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
    
        if (androidx.compose.foundation.gestures.b5.i(r11, null, r3, r4, 1, null) == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i11 = bVar.f12533f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f12533f = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        b bVar2 = bVar;
        Object obj = bVar2.f12531d;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = bVar2.f12533f;
        if (i12 == 0) {
            ResultKt.n(obj);
            if ((i10 == this.f12504d.b() && this.f12504d.c() == f10) || d0() == 0) {
                return Unit.f107790a;
            }
            bVar2.f12530c = nVar;
            bVar2.f12528a = i10;
            bVar2.f12529b = f10;
            bVar2.f12533f = 1;
            if (B(bVar2) != obj2) {
            }
            return obj2;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }
        f10 = bVar2.f12529b;
        i10 = bVar2.f12528a;
        nVar = (androidx.compose.animation.core.n) bVar2.f12530c;
        ResultKt.n(obj);
        androidx.compose.animation.core.n<Float> nVar2 = nVar;
        double d10 = f10;
        if (!(-0.5d <= d10 && d10 <= 0.5d)) {
            androidx.compose.foundation.internal.g.g("pageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5");
        }
        c cVar = new c(G(i10), f10 * f0(), nVar2, null);
        bVar2.f12530c = null;
        bVar2.f12533f = 2;
    }

    public final void z(@qd.l z0 z0Var, boolean z10, boolean z11) {
        this.f12526z.q(z0Var.X().size());
        this.f12520t = z0Var.Y() + z0Var.U();
        if (!z10 && this.f12501a) {
            this.f12502b = z0Var;
            return;
        }
        if (z10) {
            this.f12501a = true;
        }
        if (z11) {
            this.f12504d.k(z0Var.n());
        } else {
            this.f12504d.l(z0Var);
            if (!k2.f9694f) {
                F(z0Var);
            } else if (this.f12514n) {
                this.C.O(z0Var);
            }
        }
        this.f12518r.setValue(z0Var);
        I0(z0Var.i());
        H0(z0Var.h());
        n nVarR = z0Var.r();
        if (nVarR != null) {
            this.f12505e = nVarR.getIndex();
        }
        this.f12506f = z0Var.s();
        W0(z0Var);
        this.f12507g = s1.l(z0Var, d0());
        long jM = s1.m(z0Var, d0());
        long j10 = this.f12507g;
        if (jM > j10) {
            jM = j10;
        }
        this.f12508h = jM;
    }

    public o1(int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10, @qd.m h3 h3Var) {
        double d10 = f10;
        boolean z10 = false;
        if (-0.5d <= d10 && d10 <= 0.5d) {
            z10 = true;
        }
        if (!z10) {
            androidx.compose.foundation.internal.g.g("currentPageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5");
        }
        o0.g.f114490b.getClass();
        this.f12503c = y8.g(o0.g.d(o0.g.f114491c), null, 2, null);
        this.f12504d = new c1(i10, f10, this);
        this.f12505e = i10;
        this.f12507g = Long.MAX_VALUE;
        this.f12511k = d5.b(new Function1() { // from class: androidx.compose.foundation.pager.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(o1.p(this.f12457a, ((Float) obj).floatValue()));
            }
        });
        this.f12514n = true;
        this.f12515o = -1;
        this.f12518r = t8.k(s1.p(), t8.o());
        this.f12519s = s1.f12589d;
        this.f12521u = androidx.compose.foundation.interaction.i.a();
        this.f12522v = b8.b(-1);
        this.f12523w = b8.b(i10);
        this.f12524x = t8.d(t8.A(), new Function0() { // from class: androidx.compose.foundation.pager.k1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(o1.T0(this.f12471a));
            }
        });
        this.f12525y = t8.d(t8.A(), new Function0() { // from class: androidx.compose.foundation.pager.l1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(o1.V0(this.f12474a));
            }
        });
        androidx.compose.foundation.lazy.layout.t1 t1Var = new androidx.compose.foundation.lazy.layout.t1(h3Var, new Function1() { // from class: androidx.compose.foundation.pager.m1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o1.A0(this.f12477a, (z2) obj);
            }
        });
        this.f12526z = t1Var;
        d dVar = new d();
        this.A = dVar;
        this.B = new a();
        this.C = new u(dVar, t1Var, new Function0() { // from class: androidx.compose.foundation.pager.n1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(this.f12497a.d0());
            }
        });
        this.D = new androidx.compose.foundation.lazy.layout.u();
        this.E = new androidx.compose.foundation.lazy.layout.e();
        this.F = y8.g(null, null, 2, null);
        this.G = new e();
        this.H = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);
        this.I = new androidx.compose.foundation.lazy.layout.s1();
        this.J = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        this.K = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.L = y8.g(bool, null, 2, null);
        this.M = y8.g(bool, null, 2, null);
        this.N = y8.g(bool, null, 2, null);
        this.O = y8.g(bool, null, 2, null);
    }

    public /* synthetic */ o1(int i10, float f10, h3 h3Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, (i11 & 4) != 0 ? null : h3Var);
    }

    public o1(int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10) {
        this(i10, f10, null);
    }

    public o1(int i10, float f10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, null);
    }
}