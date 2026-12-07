package androidx.compose.ui.platform;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.b;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.core.view.accessibility.b0;
import androidx.lifecycle.d0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000f\b\u0001\u0018\u0000 ÿ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\nà\u0001í\u0001é\u0001Õ\u0001Ù\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0015\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010(\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)J'\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u00100J\u001b\u00101\u001a\u00020\t*\u00020\u001a2\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u0004\u0018\u000104*\u000203H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b7\u00100J\u0017\u00108\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b:\u00109J=\u0010@\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00112\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020B2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011H\u0003¢\u0006\u0004\bF\u0010GJ?\u0010M\u001a\u00020B2\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010H\u001a\u0004\u0018\u00010\u00112\b\u0010I\u001a\u0004\u0018\u00010\u00112\b\u0010J\u001a\u0004\u0018\u00010\u00112\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\bO\u00109J)\u0010S\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u0013\u0010U\u001a\u00020\u000f*\u00020+H\u0003¢\u0006\u0004\bU\u0010VJ\u0013\u0010W\u001a\u00020\u000f*\u00020+H\u0002¢\u0006\u0004\bW\u0010VJ#\u0010Z\u001a\u00020\u0013*\u00020+2\u0006\u0010X\u001a\u00020+2\u0006\u0010Y\u001a\u00020\u0013H\u0002¢\u0006\u0004\bZ\u0010[J#\u0010]\u001a\u00020\u0013*\u00020+2\u0006\u0010X\u001a\u00020+2\u0006\u0010\\\u001a\u00020\u0013H\u0002¢\u0006\u0004\b]\u0010[J1\u0010_\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020>2\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\b_\u0010`J'\u0010e\u001a\u00020d2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010a\u001a\u00020 2\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\be\u0010fJ\u001b\u0010g\u001a\u00020d*\u00020 2\u0006\u0010a\u001a\u00020 H\u0002¢\u0006\u0004\bg\u0010hJ#\u0010l\u001a\u0004\u0018\u00010k2\b\u0010i\u001a\u0004\u0018\u00010+2\u0006\u0010j\u001a\u00020dH\u0002¢\u0006\u0004\bl\u0010mJ#\u0010s\u001a\u00020r*\u00020b2\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020pH\u0002¢\u0006\u0004\bs\u0010tJ%\u0010w\u001a\u0004\u0018\u00010 *\u00020r2\u0006\u0010u\u001a\u00020#2\u0006\u0010v\u001a\u00020#H\u0002¢\u0006\u0004\bw\u0010xJ\u0015\u0010z\u001a\u0004\u0018\u00010y*\u00020rH\u0002¢\u0006\u0004\bz\u0010{J%\u0010}\u001a\u0004\u0018\u00010|*\u00020r2\u0006\u0010u\u001a\u00020#2\u0006\u0010v\u001a\u00020#H\u0002¢\u0006\u0004\b}\u0010~J(\u0010\u007f\u001a\u00020 *\u00020d2\b\b\u0002\u0010u\u001a\u00020#2\b\b\u0002\u0010v\u001a\u00020#H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J3\u0010\u0084\u0001\u001a\u0004\u0018\u00018\u0000\"\t\b\u0000\u0010\u0083\u0001*\u00020K2\b\u0010L\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010o\u001a\u00020\u0011H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00020\t2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u00020\t2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J&\u0010\u008d\u0001\u001a\u00020\t2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u008f\u0001\u0010\u000bJ\u0011\u0010\u0090\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u000bJ!\u0010\u0092\u0001\u001a\u00020\t2\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J+\u0010\u0097\u0001\u001a\u00020\u000f2\u0007\u0010\u0094\u0001\u001a\u00020\u00112\u000e\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010=H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001c\u0010\u009a\u0001\u001a\u00020\t2\b\u0010\u0099\u0001\u001a\u00030\u0095\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J.\u0010\u009e\u0001\u001a\u00020\t2\u0007\u0010\u009c\u0001\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u00112\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J%\u0010£\u0001\u001a\u00020\t2\u0007\u0010 \u0001\u001a\u00020+2\b\u0010¢\u0001\u001a\u00030¡\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¥\u0001\u001a\u00020\u00112\u0007\u0010\u0094\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J5\u0010ª\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+2\u0007\u0010§\u0001\u001a\u00020\u00112\u0007\u0010¨\u0001\u001a\u00020\u000f2\u0007\u0010©\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001b\u0010¬\u0001\u001a\u00020\t2\u0007\u0010\u009c\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\b¬\u0001\u0010\u0082\u0001J5\u0010°\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010®\u0001\u001a\u00020\u00112\u0007\u0010¯\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001a\u0010²\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001a\u0010´\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0006\b´\u0001\u0010³\u0001J\u0019\u0010µ\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0005\bµ\u0001\u0010VJ(\u0010·\u0001\u001a\u0005\u0018\u00010¶\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010+2\u0007\u0010§\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001e\u0010¹\u0001\u001a\u0004\u0018\u00010>2\b\u0010\u001f\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0019\u0010¼\u0001\u001a\u0004\u0018\u000103*\u00030»\u0001H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001b\u0010¿\u0001\u001a\u00020\t2\u0007\u0010\u0006\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001b\u0010Á\u0001\u001a\u00020\t2\u0007\u0010\u0006\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010À\u0001J\u001b\u0010Ã\u0001\u001a\u00020\t2\u0007\u0010Â\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001b\u0010Å\u0001\u001a\u00020\t2\u0007\u0010Â\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\bÅ\u0001\u0010Ä\u0001J*\u0010Æ\u0001\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u001b\u0010É\u0001\u001a\u00020\u000f2\u0007\u0010C\u001a\u00030È\u0001H\u0000¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J#\u0010Ë\u0001\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020#2\u0007\u0010\u008f\u0001\u001a\u00020#H\u0001¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001d\u0010Ï\u0001\u001a\u00030Î\u00012\b\u0010Í\u0001\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0011\u0010Ñ\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\bÑ\u0001\u0010\u000bJ\u0013\u0010Ò\u0001\u001a\u00020\tH\u0080@¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001c\u0010Ô\u0001\u001a\u00020\t2\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0000¢\u0006\u0006\bÔ\u0001\u0010\u0089\u0001R\u001b\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R0\u0010Þ\u0001\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÙ\u0001\u0010²\u0001\u0012\u0005\bÝ\u0001\u0010\u000b\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010\u0082\u0001R=\u0010ç\u0001\u001a\u000f\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u000f0ß\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bà\u0001\u0010á\u0001\u0012\u0005\bæ\u0001\u0010\u000b\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R\u0018\u0010ë\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R1\u0010ñ\u0001\u001a\u00020\u000f2\u0007\u0010ì\u0001\u001a\u00020\u000f8\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\bí\u0001\u0010î\u0001\u001a\u0005\bï\u0001\u0010\u0018\"\u0006\bð\u0001\u0010Ä\u0001R*\u0010ø\u0001\u001a\u00030ò\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bî\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R\"\u0010ü\u0001\u001a\u000b\u0012\u0005\u0012\u00030ù\u0001\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R+\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0018\u0010\u0087\u0002\u001a\u00030\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u001e\u0010\u008b\u0002\u001a\u00070\u0088\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0019\u0010\u008d\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010²\u0001R\u0019\u0010\u008f\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010²\u0001R\u001b\u0010\u0092\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u001b\u0010\u0094\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0091\u0002R\u0019\u0010\u0096\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010î\u0001R\u001f\u0010\u009b\u0002\u001a\n\u0012\u0005\u0012\u00030\u0098\u00020\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R\u001f\u0010\u009d\u0002\u001a\n\u0012\u0005\u0012\u00030\u0098\u00020\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009a\u0002R'\u0010¡\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0\u009e\u00020\u009e\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010 \u0002R&\u0010£\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0¢\u00020\u009e\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b_\u0010 \u0002R\u0018\u0010¤\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010²\u0001R\u001a\u0010¦\u0002\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b!\u0010¥\u0002R\u001f\u0010©\u0002\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010§\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010¨\u0002R\u001e\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\t0ª\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010«\u0002R\u0018\u0010\u00ad\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010î\u0001R\u001c\u0010°\u0002\u001a\u0005\u0018\u00010®\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010¯\u0002R%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8B@\u0002X\u0082\u000e¢\u0006\u000f\n\u0005\bO\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002R\u0019\u0010µ\u0002\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010´\u0002R)\u0010»\u0002\u001a\u00030¶\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010·\u0002\u001a\u0006\b\u0083\u0001\u0010¸\u0002\"\u0006\b¹\u0002\u0010º\u0002R)\u0010¾\u0002\u001a\u00030¶\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bs\u0010·\u0002\u001a\u0006\b¼\u0002\u0010¸\u0002\"\u0006\b½\u0002\u0010º\u0002R\u001e\u0010Â\u0002\u001a\u00020>8\u0000X\u0080D¢\u0006\u000f\n\u0005\bM\u0010¿\u0002\u001a\u0006\bÀ\u0002\u0010Á\u0002R\u001f\u0010Ä\u0002\u001a\u00020>8\u0000X\u0080D¢\u0006\u0010\n\u0006\bÉ\u0001\u0010¿\u0002\u001a\u0006\bÃ\u0002\u0010Á\u0002R\u0017\u0010Ç\u0002\u001a\u00030Å\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010Æ\u0002R!\u0010È\u0002\u001a\n\u0012\u0005\u0012\u00030¡\u00010\u0097\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010\u009a\u0002R\u001a\u0010Ê\u0002\u001a\u00030¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010É\u0002R\u0019\u0010Ë\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010î\u0001R\u0018\u0010Í\u0002\u001a\u00030¶\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010·\u0002R\u0018\u0010Ð\u0002\u001a\u00030Î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0002\u0010Ï\u0002R\u001f\u0010Ò\u0002\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010û\u0001R%\u0010Ó\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020\t0ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010á\u0001R\u001e\u0010Õ\u0002\u001a\t\u0012\u0005\u0012\u00030ù\u00010=8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÌ\u0002\u0010Ô\u0002R\u0016\u0010×\u0002\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0002\u0010\u0018R!\u0010Û\u0002\u001a\u0005\u0018\u00010\u0084\u00028BX\u0082\u0004¢\u0006\u000f\u0012\u0005\bÚ\u0002\u0010\u000b\u001a\u0006\bØ\u0002\u0010Ù\u0002R\u001b\u0010Ý\u0002\u001a\u00020 *\u00020\u001a8BX\u0082\u0004¢\u0006\b\u001a\u0006\bô\u0001\u0010Ü\u0002R\u0016\u0010ß\u0002\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÞ\u0002\u0010\u0018¨\u0006à\u0002"}, d2 = {"Landroidx/compose/ui/platform/q;", "Landroidx/core/view/a;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", "view", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "", "v0", "()V", "Landroidx/collection/q0;", "Landroidx/compose/ui/semantics/b0;", "currentSemanticsNodes", "", "vertical", "", "direction", "Lo0/g;", "position", "x", "(Landroidx/collection/q0;ZIJ)Z", "h0", "()Z", "virtualViewId", "Landroidx/core/view/accessibility/b0;", "B", "(I)Landroidx/core/view/accessibility/b0;", "F", "()Landroidx/core/view/accessibility/b0;", "node", "Landroid/graphics/Rect;", "u", "(Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;", "", "left", "top", "right", "bottom", "Z0", "(FFFF)Landroid/graphics/Rect;", "info", "Landroidx/compose/ui/semantics/z;", "semanticsNode", "q0", "(ILandroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V", "N0", "(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V", "R0", "(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V", "Landroidx/compose/ui/text/f;", "Landroid/text/SpannableString;", "e1", "(Landroidx/compose/ui/text/f;)Landroid/text/SpannableString;", "V0", "e0", "(I)Z", "u0", "eventType", "contentChangeType", "", "", "contentDescription", "E0", "(IILjava/lang/Integer;Ljava/util/List;)Z", "Landroid/view/accessibility/AccessibilityEvent;", "event", "D0", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "A", "(II)Landroid/view/accessibility/AccessibilityEvent;", "fromIndex", "toIndex", "itemCount", "", "text", "D", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "z", "action", "Landroid/os/Bundle;", "arguments", "o0", "(IILandroid/os/Bundle;)Z", "j0", "(Landroidx/compose/ui/semantics/z;)Z", "z0", "scrollableAncestor", "offset", "t", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;J)J", "offsetAdjustment", "x0", "extraDataKey", "s", "(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V", "nodeBoundsInScreen", "Landroidx/compose/ui/graphics/j5;", "shape", "Lo0/j;", "a0", "(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;", "a1", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Lo0/j;", "textNode", "bounds", "Landroid/graphics/RectF;", "d1", "(Landroidx/compose/ui/semantics/z;Lo0/j;)Landroid/graphics/RectF;", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/y3;", "C", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;", "leftOffset", "topOffset", "W0", "(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Rect;", "", "b1", "(Landroidx/compose/ui/graphics/y3;)[F", "Landroid/graphics/Region;", "c1", "(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Region;", "X0", "(Lo0/j;FF)Landroid/graphics/Rect;", "h1", "(I)V", "T", "g1", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "Landroidx/compose/ui/node/l0;", "layoutNode", "l0", "(Landroidx/compose/ui/node/l0;)V", "K0", "Landroidx/collection/b2;", "subtreeChangedSemanticsNodesIds", "J0", "(Landroidx/compose/ui/node/l0;Landroidx/collection/b2;)V", "y", "i1", "newSemanticsNodes", "I0", "(Landroidx/collection/q0;)V", "id", "Landroidx/compose/ui/platform/r4;", "oldScrollObservationScopes", "t0", "(ILjava/util/List;)Z", "scrollObservationScope", "w0", "(Landroidx/compose/ui/platform/r4;)V", "semanticsNodeId", "title", "G0", "(IILjava/lang/String;)V", "newNode", "Landroidx/compose/ui/platform/s4;", "oldNode", "C0", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V", "B0", "(I)I", "granularity", "forward", "extendSelection", "f1", "(Landroidx/compose/ui/semantics/z;IZZ)Z", "H0", "start", "end", "traversalMode", "M0", "(Landroidx/compose/ui/semantics/z;IIZ)Z", "I", "(Landroidx/compose/ui/semantics/z;)I", "H", "f0", "Landroidx/compose/ui/platform/b$f;", "V", "(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/b$f;", "U", "(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;", "Landroidx/compose/ui/semantics/s;", "b0", "(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;", "Landroid/view/View;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "enabled", "onAccessibilityStateChanged", "(Z)V", "onTouchExplorationStateChanged", "w", "(ZIJ)Z", "Landroid/view/MotionEvent;", "E", "(Landroid/view/MotionEvent;)Z", "d0", "(FF)I", "host", "Landroidx/core/view/accessibility/g0;", "getAccessibilityNodeProvider", "(Landroid/view/View;)Landroidx/core/view/accessibility/g0;", "n0", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m0", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "c0", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Q", "()I", "O0", "R", "hoveredVirtualViewId", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "W", "()Lkotlin/jvm/functions/Function1;", "S0", "(Lkotlin/jvm/functions/Function1;)V", "X", "onSendAccessibilityEvent", "Landroid/view/accessibility/AccessibilityManager;", "d", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "value", "e", "Z", "G", "L0", "accessibilityForceEnabledForTesting", "", "f", "J", "()J", "U0", "(J)V", "SendRecurringAccessibilityEventsIntervalMillis", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "g", "Ljava/util/List;", "_enabledServices", "h", "Ljava/lang/Boolean;", "Y", "()Ljava/lang/Boolean;", "T0", "(Ljava/lang/Boolean;)V", "requestFromAccessibilityToolForTesting", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "legacyMainHandler", "Landroidx/compose/ui/platform/q$d;", "j", "Landroidx/compose/ui/platform/q$d;", "nodeProvider", "k", "accessibilityFocusedVirtualViewId", "l", "focusedVirtualViewId", "m", "Landroidx/core/view/accessibility/b0;", "currentlyAccessibilityFocusedANI", "n", "currentlyFocusedANI", "o", "sendingFocusAffectingEvent", "Landroidx/collection/a2;", "Landroidx/compose/ui/semantics/p;", "p", "Landroidx/collection/a2;", "pendingHorizontalScrollEvents", "q", "pendingVerticalScrollEvents", "Landroidx/collection/q3;", "r", "Landroidx/collection/q3;", "actionIdToLabel", "Landroidx/collection/m2;", "labelToActionId", "accessibilityCursorPosition", "Ljava/lang/Integer;", "previousTraversedNode", "Landroidx/collection/d;", "Landroidx/collection/d;", "subtreeChangedLayoutNodes", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "boundsUpdateChannel", "currentSemanticsNodesInvalidated", "Landroidx/compose/ui/platform/q$e;", "Landroidx/compose/ui/platform/q$e;", "pendingTextTraversedEvent", "Landroidx/collection/q0;", "K", "()Landroidx/collection/q0;", "Landroidx/collection/b2;", "paneDisplayed", "Landroidx/collection/x1;", "Landroidx/collection/x1;", "()Landroidx/collection/x1;", "Q0", "(Landroidx/collection/x1;)V", "idToBeforeMap", "S", "P0", "idToAfterMap", "Ljava/lang/String;", "N", "()Ljava/lang/String;", "ExtraDataTestTraversalBeforeVal", "M", "ExtraDataTestTraversalAfterVal", "Landroidx/compose/ui/text/platform/e0;", "Landroidx/compose/ui/text/platform/e0;", "urlSpanCache", "previousSemanticsNodes", "Landroidx/compose/ui/platform/s4;", "previousSemanticsRoot", "checkingForSemanticsChanges", "L", "drawingOrder", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "semanticsChangeChecker", "", "scrollObservationScopes", "scheduleScrollEventIfNeededLambda", "()Ljava/util/List;", "enabledServices", "i0", "isTouchExplorationEnabled", "O", "()Landroid/os/Handler;", "P", "handler", "(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;", "boundsInScreen", "g0", "isEnabled", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntList.kt\nandroidx/collection/IntList\n+ 13 IntList.kt\nandroidx/collection/IntListKt\n+ 14 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 15 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 16 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 17 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 18 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 19 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 20 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 21 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 22 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 23 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 24 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 25 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 26 IntSet.kt\nandroidx/collection/IntSet\n+ 27 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 28 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,3654:1\n111#2,2:3655\n65#2:3694\n69#2:3697\n65#2:3700\n69#2:3703\n65#2:3771\n69#2:3774\n65#2:3776\n69#2:3779\n65#2:3900\n69#2:3903\n65#2:3906\n69#2:3909\n397#3,3:3657\n354#3,6:3660\n364#3,3:3667\n367#3,9:3671\n400#3:3680\n425#3:3709\n382#3,4:3988\n354#3,6:3992\n364#3,3:3999\n367#3,9:4003\n386#3:4012\n390#3,3:4013\n354#3,6:4016\n364#3,3:4023\n367#3,2:4027\n370#3,6:4068\n393#3:4074\n425#3:4080\n425#3:4111\n1399#4:3666\n1270#4:3670\n1399#4:3721\n1270#4:3725\n1399#4:3804\n1270#4:3808\n1399#4:3973\n1270#4:3977\n1399#4:3998\n1270#4:4002\n1399#4:4022\n1270#4:4026\n1399#4:4044\n1270#4:4048\n1399#4:4093\n1270#4:4097\n78#5,5:3681\n78#5,5:4029\n30#6:3686\n30#6:3690\n30#6:3782\n30#6:3786\n30#6:3892\n30#6:3896\n30#6:3941\n53#7,3:3687\n53#7,3:3691\n60#7:3695\n70#7:3698\n60#7:3701\n70#7:3704\n60#7:3761\n70#7:3764\n60#7:3772\n70#7:3775\n60#7:3777\n70#7:3780\n53#7,3:3783\n53#7,3:3787\n53#7,3:3893\n53#7,3:3897\n60#7:3901\n70#7:3904\n60#7:3907\n70#7:3910\n60#7:3913\n70#7:3916\n60#7:3919\n70#7:3922\n60#7:3925\n70#7:3928\n60#7:3931\n70#7:3934\n53#7,3:3942\n23#8:3696\n23#8:3699\n23#8:3702\n23#8:3705\n23#8:3762\n23#8:3765\n23#8:3773\n23#8:3778\n23#8:3781\n23#8:3902\n23#8:3905\n23#8:3908\n23#8:3911\n23#8:3914\n23#8:3917\n23#8:3920\n23#8:3923\n23#8:3926\n23#8:3929\n23#8:3932\n23#8:3935\n35#9,3:3706\n39#9:3710\n35#9,3:3745\n39#9:3749\n71#9,5:3750\n71#9,5:3755\n35#9,5:3766\n35#9,5:4051\n35#9,5:4056\n35#9,3:4077\n39#9:4081\n35#9,3:4108\n39#9:4112\n231#10,3:3711\n200#10,7:3714\n211#10,3:3722\n214#10,2:3726\n217#10,6:3729\n234#10:3735\n231#10,3:3794\n200#10,7:3797\n211#10,3:3805\n214#10,9:3809\n234#10:3818\n1#11:3728\n65#12:3736\n65#12:3737\n237#12,6:3739\n905#13:3738\n438#14:3748\n57#15:3760\n61#15:3763\n37#16:3790\n36#16,3:3791\n91#17:3819\n91#17:3945\n91#17:3946\n628#18,11:3820\n654#18,3:3831\n639#18,2:3834\n642#18,2:3886\n657#18,3:3888\n644#18:3891\n573#19:3836\n586#19,12:3837\n602#19,2:3850\n604#19,8:3855\n612#19,9:3866\n621#19,8:3878\n247#20:3849\n240#21,3:3852\n243#21,3:3875\n1107#22:3863\n1085#22,2:3864\n48#23:3912\n53#23:3915\n48#23:3918\n53#23:3921\n48#23:3924\n53#23:3927\n48#23:3930\n53#23:3933\n36#24,5:3936\n27#25,5:3947\n27#25,5:3952\n27#25,5:3957\n27#25,5:4113\n27#25,5:4118\n255#26,4:3962\n225#26,7:3966\n236#26,3:3974\n239#26,9:3978\n259#26:3987\n255#26,4:4082\n225#26,7:4086\n236#26,3:4094\n239#26,9:4098\n259#26:4107\n357#27,4:4034\n329#27,6:4038\n339#27,3:4045\n342#27,2:4049\n345#27,6:4061\n361#27:4067\n138#28,2:4075\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n469#1:3655,2\n606#1:3694\n607#1:3697\n608#1:3700\n609#1:3703\n1834#1:3771\n1834#1:3774\n1857#1:3776\n1858#1:3779\n2134#1:3900\n2135#1:3903\n2136#1:3906\n2137#1:3909\n478#1:3657,3\n478#1:3660,6\n478#1:3667,3\n478#1:3671,9\n478#1:3680\n670#1:3709\n2546#1:3988,4\n2546#1:3992,6\n2546#1:3999,3\n2546#1:4003,9\n2546#1:4012\n2569#1:4013,3\n2569#1:4016,6\n2569#1:4023,3\n2569#1:4027,2\n2569#1:4068,6\n2569#1:4074\n3058#1:4080\n3077#1:4111\n478#1:3666\n478#1:3670\n949#1:3721\n949#1:3725\n2035#1:3804\n2035#1:3808\n2528#1:3973\n2528#1:3977\n2546#1:3998\n2546#1:4002\n2569#1:4022\n2569#1:4026\n2580#1:4044\n2580#1:4048\n3068#1:4093\n3068#1:4097\n549#1:3681,5\n2574#1:4029,5\n600#1:3686\n601#1:3690\n1871#1:3782\n1906#1:3786\n2128#1:3892\n2130#1:3896\n2253#1:3941\n600#1:3687,3\n601#1:3691,3\n606#1:3695\n607#1:3698\n608#1:3701\n609#1:3704\n1552#1:3761\n1587#1:3764\n1834#1:3772\n1834#1:3775\n1857#1:3777\n1858#1:3780\n1871#1:3783,3\n1906#1:3787,3\n2128#1:3893,3\n2130#1:3897,3\n2134#1:3901\n2135#1:3904\n2136#1:3907\n2137#1:3910\n2159#1:3913\n2160#1:3916\n2161#1:3919\n2162#1:3922\n2163#1:3925\n2164#1:3928\n2165#1:3931\n2166#1:3934\n2253#1:3942,3\n606#1:3696\n607#1:3699\n608#1:3702\n609#1:3705\n1552#1:3762\n1587#1:3765\n1834#1:3773\n1857#1:3778\n1858#1:3781\n2134#1:3902\n2135#1:3905\n2136#1:3908\n2137#1:3911\n2159#1:3914\n2160#1:3917\n2161#1:3920\n2162#1:3923\n2163#1:3926\n2164#1:3929\n2165#1:3932\n2166#1:3935\n669#1:3706,3\n669#1:3710\n1115#1:3745,3\n1115#1:3749\n1126#1:3750,5\n1133#1:3755,5\n1723#1:3766,5\n2877#1:4051,5\n2879#1:4056,5\n3057#1:4077,3\n3057#1:4081\n3075#1:4108,3\n3075#1:4112\n949#1:3711,3\n949#1:3714,7\n949#1:3722,3\n949#1:3726,2\n949#1:3729,6\n949#1:3735\n2035#1:3794,3\n2035#1:3797,7\n2035#1:3805,3\n2035#1:3809,9\n2035#1:3818\n1095#1:3736\n1098#1:3737\n1112#1:3739,6\n1111#1:3738\n1116#1:3748\n1552#1:3760\n1587#1:3763\n1961#1:3790\n1961#1:3791,3\n2076#1:3819\n2268#1:3945\n2484#1:3946\n2076#1:3820,11\n2076#1:3831,3\n2076#1:3834,2\n2076#1:3886,2\n2076#1:3888,3\n2076#1:3891\n2076#1:3836\n2076#1:3837,12\n2076#1:3850,2\n2076#1:3855,8\n2076#1:3866,9\n2076#1:3878,8\n2076#1:3849\n2076#1:3852,3\n2076#1:3875,3\n2076#1:3863\n2076#1:3864,2\n2159#1:3912\n2160#1:3915\n2161#1:3918\n2162#1:3921\n2163#1:3924\n2164#1:3927\n2165#1:3930\n2166#1:3933\n2175#1:3936,5\n2510#1:3947,5\n2519#1:3952,5\n2522#1:3957,5\n2348#1:4113,5\n2349#1:4118,5\n2528#1:3962,4\n2528#1:3966,7\n2528#1:3974,3\n2528#1:3978,9\n2528#1:3987\n3068#1:4082,4\n3068#1:4086,7\n3068#1:4094,3\n3068#1:4098,9\n3068#1:4107\n2580#1:4034,4\n2580#1:4038,6\n2580#1:4045,3\n2580#1:4049,2\n2580#1:4061,6\n2580#1:4067\n2954#1:4075,2\n*E\n"})
public final class q extends androidx.core.view.a implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final int A2 = 0;
    public static final int B2 = 1;
    public static final int C2 = 2;
    public static final int G2 = 100000;
    public static final int H2 = -1;
    public static final int I2 = 20;
    public static final int J2 = 8192;
    public static final long K2 = 1000;
    public static final int Z = 8;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f35581p0 = Integer.MIN_VALUE;

    @qd.l
    private androidx.collection.b2 A;

    @qd.l
    private androidx.collection.x1 B;

    @qd.l
    private androidx.collection.x1 C;

    @qd.l
    private final String D;

    @qd.l
    private final String E;

    @qd.l
    private final androidx.compose.ui.text.platform.e0 F;

    @qd.l
    private androidx.collection.a2<s4> G;

    @qd.l
    private s4 H;
    private boolean I;

    @qd.l
    private final androidx.collection.x1 L;

    @qd.l
    private final Runnable M;

    @qd.l
    private final List<r4> Q;

    @qd.l
    private final Function1<r4, Unit> X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35589b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Function1<? super AccessibilityEvent, Boolean> f35590c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final AccessibilityManager f35591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private List<? extends AccessibilityServiceInfo> f35594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Boolean f35595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Handler f35596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private d f35597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f35598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f35599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private androidx.core.view.accessibility.b0 f35600m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.core.view.accessibility.b0 f35601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35602o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<androidx.compose.ui.semantics.p> f35603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<androidx.compose.ui.semantics.p> f35604q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.collection.q3<androidx.collection.q3<CharSequence>> f35605r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.collection.q3<androidx.collection.m2<CharSequence>> f35606s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f35607t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private Integer f35608u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.collection.d<androidx.compose.ui.node.l0> f35609v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<Unit> f35610w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f35611x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private e f35612y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private androidx.collection.q0<androidx.compose.ui.semantics.b0> f35613z;

    @qd.l
    public static final String Q1 = "android.widget.EditText";

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @qd.l
    public static final String f35582p1 = "android.view.View";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.l
    public static final String f35583p2 = "android.widget.TextView";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @qd.l
    public static final String f35587z2 = "androidx.compose.ui.semantics.shapeType";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.l
    public static final String f35586y2 = "androidx.compose.ui.semantics.id";

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @qd.l
    public static final String f35585x2 = "androidx.compose.ui.semantics.testTag";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @qd.l
    public static final String f35584w2 = "AccessibilityDelegate";

    @qd.l
    public static final String F2 = "androidx.compose.ui.semantics.shapeRegion";

    @qd.l
    public static final String E2 = "androidx.compose.ui.semantics.shapeCorners";

    @qd.l
    public static final String D2 = "androidx.compose.ui.semantics.shapeRect";

    @qd.l
    public static final c Y = new c();

    @qd.l
    private static final androidx.collection.m0 L2 = androidx.collection.n0.h(i0.b.f33511a, i0.b.f33512b, i0.b.f33523m, i0.b.f33534x, i0.b.A, i0.b.B, i0.b.C, i0.b.D, i0.b.E, i0.b.F, i0.b.f33513c, i0.b.f33514d, i0.b.f33515e, i0.b.f33516f, i0.b.f33517g, i0.b.f33518h, i0.b.f33519i, i0.b.f33520j, i0.b.f33521k, i0.b.f33522l, i0.b.f33524n, i0.b.f33525o, i0.b.f33526p, i0.b.f33527q, i0.b.f33528r, i0.b.f33529s, i0.b.f33530t, i0.b.f33531u, i0.b.f33532v, i0.b.f33533w, i0.b.f33535y, i0.b.f33536z);

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/q$a;", "", "<init>", "()V", "Landroidx/core/view/accessibility/b0;", "info", "Landroidx/compose/ui/semantics/z;", "semanticsNode", "", "a", "(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.x0(24)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f35614a = new a();

        private a() {
        }

        @JvmStatic
        public static final void a(@qd.l androidx.core.view.accessibility.b0 b0Var, @qd.l androidx.compose.ui.semantics.z zVar) {
            androidx.compose.ui.semantics.a aVar;
            if (!r.n(zVar) || (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), androidx.compose.ui.semantics.r.f36017a.B())) == null) {
                return;
            }
            b0Var.b(new b0.a(R.id.accessibilityActionSetProgress, aVar.b()));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/q$b;", "", "<init>", "()V", "Landroidx/core/view/accessibility/b0;", "info", "Landroidx/compose/ui/semantics/z;", "semanticsNode", "", "a", "(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.x0(29)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f35615a = new b();

        private b() {
        }

        @JvmStatic
        public static final void a(@qd.l androidx.core.view.accessibility.b0 b0Var, @qd.l androidx.compose.ui.semantics.z zVar) {
            androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) androidx.compose.ui.semantics.t.a(zVar.G(), androidx.compose.ui.semantics.f0.f35911a.H());
            if (r.n(zVar)) {
                androidx.compose.ui.semantics.n.f35988b.getClass();
                int i10 = androidx.compose.ui.semantics.n.f35997k;
                if (nVar != null && nVar.p() == i10) {
                    return;
                }
                androidx.compose.ui.semantics.s sVarG = zVar.G();
                androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
                androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVarG, rVar.t());
                if (aVar != null) {
                    b0Var.b(new b0.a(R.id.accessibilityActionPageUp, aVar.b()));
                }
                androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.q());
                if (aVar2 != null) {
                    b0Var.b(new b0.a(R.id.accessibilityActionPageDown, aVar2.b()));
                }
                androidx.compose.ui.semantics.a aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.r());
                if (aVar3 != null) {
                    b0Var.b(new b0.a(R.id.accessibilityActionPageLeft, aVar3.b()));
                }
                androidx.compose.ui.semantics.a aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.s());
                if (aVar4 != null) {
                    b0Var.b(new b0.a(R.id.accessibilityActionPageRight, aVar4.b()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\tR\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/ui/platform/q$c;", "", "<init>", "()V", "", "InvalidId", "I", "", "ClassName", "Ljava/lang/String;", "TextFieldClassName", "TextClassName", "LogTag", "ExtraDataTestTagKey", "ExtraDataIdKey", "ExtraDataShapeTypeKey", "ExtraDataShapeTypeRectangle", "ExtraDataShapeTypeRounded", "ExtraDataShapeTypeGeneric", "ExtraDataShapeRectKey", "ExtraDataShapeRectCornersKey", "ExtraDataShapeRegionKey", "ParcelSafeTextLength", "AccessibilityCursorPositionUndefined", "AccessibilitySliderStepsCount", "CONTENT_CHANGE_TYPE_CHECKED", "", "TextTraversedEventTimeoutMillis", "J", "Landroidx/collection/m0;", "AccessibilityActionsResourceIds", "Landroidx/collection/m0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/q$d;", "Landroidx/core/view/accessibility/g0;", "<init>", "(Landroidx/compose/ui/platform/q;)V", "", "virtualViewId", "Landroidx/core/view/accessibility/b0;", "b", "(I)Landroidx/core/view/accessibility/b0;", "action", "Landroid/os/Bundle;", "arguments", "", "f", "(IILandroid/os/Bundle;)Z", "info", "", "extraDataKey", "", "a", "(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V", "focus", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class d extends androidx.core.view.accessibility.g0 {
        public d() {
        }

        @Override // androidx.core.view.accessibility.g0
        public void a(int i10, @qd.l androidx.core.view.accessibility.b0 b0Var, @qd.l String str, @qd.m Bundle bundle) {
            q.this.s(i10, b0Var, str, bundle);
        }

        @Override // androidx.core.view.accessibility.g0
        @qd.m
        public androidx.core.view.accessibility.b0 b(int i10) {
            androidx.core.view.accessibility.b0 b0VarB = q.this.B(i10);
            q qVar = q.this;
            if (qVar.f35602o) {
                if (i10 == qVar.f35598k) {
                    qVar.f35600m = b0VarB;
                }
                if (i10 == qVar.f35599l) {
                    qVar.f35601n = b0VarB;
                }
            }
            return b0VarB;
        }

        @Override // androidx.core.view.accessibility.g0
        @qd.m
        public androidx.core.view.accessibility.b0 d(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return b(q.this.f35598k);
                }
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown focus type: ", i10));
            }
            if (q.this.f35599l == Integer.MIN_VALUE) {
                return null;
            }
            return b(q.this.f35599l);
        }

        @Override // androidx.core.view.accessibility.g0
        public boolean f(int i10, int i11, @qd.m Bundle bundle) {
            return q.this.o0(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/platform/q$e;", "", "Landroidx/compose/ui/semantics/z;", "node", "", "action", "granularity", "fromIndex", "toIndex", "", "traverseTime", "<init>", "(Landroidx/compose/ui/semantics/z;IIIIJ)V", "a", "Landroidx/compose/ui/semantics/z;", "d", "()Landroidx/compose/ui/semantics/z;", "b", "I", "()I", "c", "e", "f", "J", "()J", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.semantics.z f35617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f35618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f35619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f35620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f35621e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f35622f;

        public e(@qd.l androidx.compose.ui.semantics.z zVar, int i10, int i11, int i12, int i13, long j10) {
            this.f35617a = zVar;
            this.f35618b = i10;
            this.f35619c = i11;
            this.f35620d = i12;
            this.f35621e = i13;
            this.f35622f = j10;
        }

        public final int a() {
            return this.f35618b;
        }

        public final int b() {
            return this.f35620d;
        }

        public final int c() {
            return this.f35619c;
        }

        @qd.l
        public final androidx.compose.ui.semantics.z d() {
            return this.f35617a;
        }

        public final int e() {
            return this.f35621e;
        }

        public final long f() {
            return this.f35622f;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", i = {0, 1}, l = {2374, 2410}, m = "boundsUpdatesEventLoop$ui", n = {"subtreeChangedSemanticsNodesIds", "subtreeChangedSemanticsNodesIds"}, s = {"L$0", "L$0"}, v = 1)
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f35623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f35624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f35625c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f35627e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35625c = obj;
            this.f35627e |= Integer.MIN_VALUE;
            return q.this.v(this);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/z;", "it", "", "d", "(Landroidx/compose/ui/semantics/z;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<androidx.compose.ui.semantics.z, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f35628b = new g(1);

        g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.semantics.z zVar) {
            return Boolean.valueOf(androidx.compose.ui.semantics.c0.a(zVar));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"androidx/compose/ui/platform/q$h", "Landroidx/compose/ui/semantics/k0;", "T", "Landroidx/compose/ui/semantics/j0;", "key", "value", "", "b", "(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V", "", "a", "Z", "()Z", "c", "(Z)V", "hasMatchedShape", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements androidx.compose.ui.semantics.k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f35629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f35630b;

        h(androidx.compose.ui.graphics.j5 j5Var) {
            this.f35630b = j5Var;
        }

        public final boolean a() {
            return this.f35629a;
        }

        @Override // androidx.compose.ui.semantics.k0
        public <T> void b(androidx.compose.ui.semantics.j0<T> j0Var, T t10) {
            if (t10 == this.f35630b) {
                this.f35629a = true;
            }
        }

        public final void c(boolean z10) {
            this.f35629a = z10;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/accessibility/AccessibilityEvent;", "it", "", "d", "(Landroid/view/accessibility/AccessibilityEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function1<AccessibilityEvent, Boolean> {
        i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(q.this.c0().getParent().requestSendAccessibilityEvent(q.this.c0(), accessibilityEvent));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r4 f35632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f35633c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(r4 r4Var, q qVar) {
            super(0);
            this.f35632b = r4Var;
            this.f35633c = qVar;
        }

        public final void d() {
            androidx.compose.ui.semantics.z zVarB;
            androidx.compose.ui.node.l0 l0VarU;
            androidx.compose.ui.semantics.p pVarB = this.f35632b.b();
            androidx.compose.ui.semantics.p pVarF = this.f35632b.f();
            Float fC = this.f35632b.c();
            Float fD = this.f35632b.d();
            float fFloatValue = (pVarB == null || fC == null) ? 0.0f : pVarB.c().invoke().floatValue() - fC.floatValue();
            float fFloatValue2 = (pVarF == null || fD == null) ? 0.0f : pVarF.c().invoke().floatValue() - fD.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iB0 = this.f35633c.B0(this.f35632b.e());
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) this.f35633c.K().n(this.f35633c.f35598k);
                if (b0Var != null) {
                    q qVar = this.f35633c;
                    try {
                        androidx.core.view.accessibility.b0 b0Var2 = qVar.f35600m;
                        if (b0Var2 != null) {
                            b0Var2.f1(qVar.u(b0Var));
                            Unit unit = Unit.f107790a;
                        }
                    } catch (IllegalStateException unused) {
                        Unit unit2 = Unit.f107790a;
                    }
                }
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) this.f35633c.K().n(this.f35633c.f35599l);
                if (b0Var3 != null) {
                    q qVar2 = this.f35633c;
                    try {
                        androidx.core.view.accessibility.b0 b0Var4 = qVar2.f35601n;
                        if (b0Var4 != null) {
                            b0Var4.f1(qVar2.u(b0Var3));
                            Unit unit3 = Unit.f107790a;
                        }
                    } catch (IllegalStateException unused2) {
                        Unit unit4 = Unit.f107790a;
                    }
                }
                this.f35633c.c0().invalidate();
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) this.f35633c.K().n(iB0);
                if (b0Var5 != null && (zVarB = b0Var5.b()) != null && (l0VarU = zVarB.u()) != null) {
                    q qVar3 = this.f35633c;
                    if (pVarB != null) {
                        qVar3.f35603p.j0(iB0, pVarB);
                    }
                    if (pVarF != null) {
                        qVar3.f35604q.j0(iB0, pVarF);
                    }
                    qVar3.l0(l0VarU);
                }
            }
            if (pVarB != null) {
                this.f35632b.h(pVarB.c().invoke());
            }
            if (pVarF != null) {
                this.f35632b.i(pVarF.c().invoke());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/r4;", "it", "", "d", "(Landroidx/compose/ui/platform/r4;)V"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function1<r4, Unit> {
        k() {
            super(1);
        }

        public final void d(r4 r4Var) {
            q.this.w0(r4Var);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(r4 r4Var) {
            d(r4Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "it", "", "d", "(Landroidx/compose/ui/node/l0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function1<androidx.compose.ui.node.l0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f35635b = new l(1);

        l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.node.l0 l0Var) {
            androidx.compose.ui.semantics.s sVarX0 = l0Var.x0();
            boolean z10 = false;
            if (sVarX0 != null && sVarX0.t()) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "it", "", "d", "(Landroidx/compose/ui/node/l0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,3654:1\n91#2:3655\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1\n*L\n2485#1:3655\n*E\n"})
    static final class m extends Lambda implements Function1<androidx.compose.ui.node.l0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f35636b = new m(1);

        m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(androidx.compose.ui.node.l0 l0Var) {
            return Boolean.valueOf(l0Var.D0().s(8));
        }
    }

    public q(@qd.l AndroidComposeView androidComposeView) {
        this.f35588a = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f35591d = (AccessibilityManager) systemService;
        this.f35593f = 100L;
        this.f35596i = new Handler(Looper.getMainLooper());
        this.f35597j = new d();
        this.f35598k = Integer.MIN_VALUE;
        this.f35599l = Integer.MIN_VALUE;
        this.f35603p = new androidx.collection.a2<>(0, 1, null);
        this.f35604q = new androidx.collection.a2<>(0, 1, null);
        this.f35605r = new androidx.collection.q3<>(0, 1, null);
        this.f35606s = new androidx.collection.q3<>(0, 1, null);
        this.f35607t = -1;
        this.f35609v = new androidx.collection.d<>(0, 1, null);
        this.f35610w = kotlinx.coroutines.channels.s.d(1, null, null, 6, null);
        this.f35611x = true;
        this.f35613z = androidx.collection.r0.d();
        this.A = new androidx.collection.b2(0, 1, null);
        this.B = new androidx.collection.x1(0, 1, null);
        this.C = new androidx.collection.x1(0, 1, null);
        this.D = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.F = new androidx.compose.ui.text.platform.e0();
        this.G = androidx.collection.r0.j();
        this.H = new s4(androidComposeView.b().e(), androidx.collection.r0.d());
        this.L = androidx.collection.i0.j();
        androidComposeView.addOnAttachStateChangeListener(this);
        this.M = new Runnable() { // from class: androidx.compose.ui.platform.p
            @Override // java.lang.Runnable
            public final void run() {
                q.A0(this.f35577a);
            }
        };
        this.Q = new ArrayList();
        this.X = new k();
    }

    @androidx.annotation.m1
    private final AccessibilityEvent A(int i10, int i11) {
        androidx.compose.ui.semantics.b0 b0Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.f35588a.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.f35588a, i10);
        if (g0() && (b0Var = (androidx.compose.ui.semantics.b0) K().n(i10)) != null) {
            androidx.compose.ui.semantics.s sVarG = b0Var.b().G();
            androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
            accessibilityEventObtain.setPassword(sVarG.e(f0Var.F()));
            androidx.core.view.accessibility.b.i(accessibilityEventObtain, Intrinsics.g(androidx.compose.ui.semantics.t.a(b0Var.b().G(), f0Var.y()), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(q qVar) {
        Trace.beginSection("measureAndLayout");
        try {
            androidx.compose.ui.node.z1.j(qVar.f35588a, false, 1, null);
            Unit unit = Unit.f107790a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                qVar.y();
                Trace.endSection();
                qVar.I = false;
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.core.view.accessibility.b0 B(int i10) {
        if (this.f35588a.M1().p().getLifecycle().d() == d0.b.DESTROYED) {
            return F();
        }
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) K().n(i10);
        if (b0Var == null) {
            return F();
        }
        androidx.compose.ui.semantics.z zVarB = b0Var.b();
        boolean zG = Intrinsics.g(androidx.compose.ui.semantics.t.a(zVarB.r(), androidx.compose.ui.semantics.f0.f35911a.y()), Boolean.TRUE);
        if (zG && !h0()) {
            return null;
        }
        androidx.core.view.accessibility.b0 b0VarO0 = androidx.core.view.accessibility.b0.O0();
        b0VarO0.a1(zG);
        if (i10 == -1) {
            ViewParent parentForAccessibility = this.f35588a.getParentForAccessibility();
            b0VarO0.R1(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            androidx.compose.ui.semantics.z zVarX = zVarB.x();
            Integer numValueOf = zVarX != null ? Integer.valueOf(zVarX.s()) : null;
            if (numValueOf == null) {
                u0.a.j("semanticsNode " + i10 + " has null parent");
                throw new KotlinNothingValueException();
            }
            int iIntValue = numValueOf.intValue();
            b0VarO0.S1(this.f35588a, iIntValue != this.f35588a.b().e().s() ? iIntValue : -1);
        }
        b0VarO0.d2(this.f35588a, i10);
        b0VarO0.f1(u(b0Var));
        q0(i10, b0VarO0, zVarB);
        return b0VarO0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B0(int i10) {
        if (i10 == this.f35588a.b().e().s()) {
            return -1;
        }
        return i10;
    }

    private final androidx.compose.ui.graphics.y3 C(androidx.compose.ui.graphics.j5 j5Var, long j10, androidx.compose.ui.unit.x xVar) {
        return j5Var.a(j10, xVar, this.f35588a.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C0(androidx.compose.ui.semantics.z zVar, s4 s4Var) {
        androidx.collection.b2 b2VarK = androidx.collection.t0.k();
        List<androidx.compose.ui.semantics.z> listB = zVar.B();
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.semantics.z zVar2 = listB.get(i10);
            if (K().e(zVar2.s())) {
                if (!s4Var.a().d(zVar2.s())) {
                    l0(zVar.u());
                    return;
                }
                b2VarK.G(zVar2.s());
            }
        }
        androidx.collection.b2 b2VarA = s4Var.a();
        int[] iArr = b2VarA.f6188b;
        long[] jArr = b2VarA.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128 && !b2VarK.d(iArr[(i11 << 3) + i13])) {
                            l0(zVar.u());
                            return;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 == length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        List<androidx.compose.ui.semantics.z> listB2 = zVar.B();
        int size2 = listB2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            androidx.compose.ui.semantics.z zVar3 = listB2.get(i14);
            s4 s4Var2 = (s4) this.G.n(zVar3.s());
            if (s4Var2 != null && K().e(zVar3.s())) {
                C0(zVar3, s4Var2);
            }
        }
    }

    private final AccessibilityEvent D(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventA = A(i10, 8192);
        if (num != null) {
            accessibilityEventA.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventA.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventA.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventA.getText().add(charSequence);
        }
        return accessibilityEventA;
    }

    private final boolean D0(AccessibilityEvent accessibilityEvent) {
        if (!g0()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f35602o = true;
        }
        try {
            return this.f35590c.invoke(accessibilityEvent).booleanValue();
        } finally {
            this.f35602o = false;
        }
    }

    private final boolean E0(int i10, int i11, Integer num, List<String> list) {
        if (i10 == Integer.MIN_VALUE || !g0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventA = A(i10, i11);
        if (num != null) {
            accessibilityEventA.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventA.setContentDescription(androidx.compose.ui.util.e.r(list, ",", null, null, 0, null, null, 62, null));
        }
        return D0(accessibilityEventA);
    }

    private final androidx.core.view.accessibility.b0 F() {
        if (this.f35591d.isEnabled()) {
            return null;
        }
        return androidx.core.view.accessibility.b0.O0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean F0(q qVar, int i10, int i11, Integer num, List list, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        if ((i12 & 8) != 0) {
            list = null;
        }
        return qVar.E0(i10, i11, num, list);
    }

    private final void G0(int i10, int i11, String str) {
        AccessibilityEvent accessibilityEventA = A(B0(i10), 32);
        accessibilityEventA.setContentChangeTypes(i11);
        if (str != null) {
            accessibilityEventA.getText().add(str);
        }
        D0(accessibilityEventA);
    }

    private final int H(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        return (sVarG.e(f0Var.d()) || !zVar.G().e(f0Var.Q())) ? this.f35607t : (int) (((androidx.compose.ui.text.t4) zVar.G().l(f0Var.Q())).r() & 4294967295L);
    }

    private final void H0(int i10) {
        e eVar = this.f35612y;
        if (eVar != null) {
            if (i10 != eVar.d().s()) {
                return;
            }
            if (SystemClock.uptimeMillis() - eVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventA = A(B0(eVar.d().s()), 131072);
                accessibilityEventA.setFromIndex(eVar.b());
                accessibilityEventA.setToIndex(eVar.e());
                accessibilityEventA.setAction(eVar.a());
                accessibilityEventA.setMovementGranularity(eVar.c());
                accessibilityEventA.getText().add(U(eVar.d()));
                D0(accessibilityEventA);
            }
        }
        this.f35612y = null;
    }

    private final int I(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        return (sVarG.e(f0Var.d()) || !zVar.G().e(f0Var.Q())) ? this.f35607t : (int) (((androidx.compose.ui.text.t4) zVar.G().l(f0Var.Q())).r() >> 32);
    }

    private final void I0(androidx.collection.q0<androidx.compose.ui.semantics.b0> q0Var) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i10;
        int i11;
        int i12;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i13;
        char c10;
        int i14;
        androidx.compose.ui.semantics.z zVar;
        int i15;
        boolean zX;
        int i16;
        int[] iArr3;
        int i17;
        int i18;
        long[] jArr3;
        int i19;
        ArrayList arrayList3;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z10;
        AccessibilityEvent accessibilityEventD;
        q qVar = this;
        androidx.collection.q0<androidx.compose.ui.semantics.b0> q0Var2 = q0Var;
        ArrayList arrayList4 = new ArrayList(qVar.Q);
        qVar.Q.clear();
        int[] iArr4 = q0Var2.f6156b;
        long[] jArr4 = q0Var2.f6155a;
        int i25 = 2;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i26 = 0;
        while (true) {
            long j10 = jArr4[i26];
            char c11 = 7;
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i27 = 8;
                int i28 = 8 - ((~(i26 - length)) >>> 31);
                long j11 = j10;
                int i29 = 0;
                while (i29 < i28) {
                    if ((j11 & 255) < 128) {
                        int i30 = iArr4[(i26 << 3) + i29];
                        s4 s4Var = (s4) qVar.G.n(i30);
                        if (s4Var == null) {
                            i11 = i29;
                            i12 = i28;
                            arrayList2 = arrayList4;
                            iArr2 = iArr4;
                            jArr2 = jArr4;
                            i13 = i25;
                            c10 = c11;
                        } else {
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) q0Var2.n(i30);
                            androidx.compose.ui.semantics.z zVarB = b0Var != null ? b0Var.b() : null;
                            if (zVarB == null) {
                                throw androidx.compose.ui.autofill.a.a("no value for specified key");
                            }
                            androidx.collection.r2<androidx.compose.ui.semantics.j0<?>, Object> r2VarQ = zVarB.G().q();
                            i13 = i25;
                            Object[] objArr = r2VarQ.f6001b;
                            Object[] objArr2 = r2VarQ.f6002c;
                            long[] jArr5 = r2VarQ.f6000a;
                            c10 = c11;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i31 = i27;
                                zVar = zVarB;
                                zX = false;
                                int i32 = 0;
                                while (true) {
                                    long j12 = jArr5[i32];
                                    long[] jArr6 = jArr5;
                                    if ((((~j12) << c10) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i33 = 8 - ((~(i32 - length2)) >>> 31);
                                        long j13 = j12;
                                        int i34 = 0;
                                        while (i34 < i33) {
                                            if ((j13 & 255) < 128) {
                                                int i35 = (i32 << 3) + i34;
                                                Object obj = objArr[i35];
                                                Object obj2 = objArr2[i35];
                                                androidx.compose.ui.semantics.j0 j0Var = (androidx.compose.ui.semantics.j0) obj;
                                                androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
                                                i18 = i29;
                                                if (((Intrinsics.g(j0Var, f0Var.m()) || Intrinsics.g(j0Var, f0Var.U())) ? qVar.t0(i30, arrayList4) : false) || !Intrinsics.g(obj2, androidx.compose.ui.semantics.t.a(s4Var.b(), j0Var))) {
                                                    if (Intrinsics.g(j0Var, f0Var.E())) {
                                                        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.String");
                                                        String str = (String) obj2;
                                                        if (s4Var.b().e(f0Var.E())) {
                                                            qVar.G0(i30, i31, str);
                                                        }
                                                        Unit unit = Unit.f107790a;
                                                    } else {
                                                        if (Intrinsics.g(j0Var, f0Var.L())) {
                                                            i20 = i34;
                                                            int i36 = i32;
                                                            iArr3 = iArr4;
                                                            i17 = i36;
                                                            arrayList3 = arrayList4;
                                                            i19 = i28;
                                                            i21 = i30;
                                                            F0(qVar, qVar.B0(i30), 2048, 64, null, 8, null);
                                                            F0(qVar, qVar.B0(i21), 2048, 0, null, 8, null);
                                                        } else {
                                                            int i37 = i32;
                                                            iArr3 = iArr4;
                                                            i17 = i37;
                                                            i19 = i28;
                                                            i20 = i34;
                                                            arrayList3 = arrayList4;
                                                            i21 = i30;
                                                            if (Intrinsics.g(j0Var, f0Var.S())) {
                                                                F0(qVar, qVar.B0(i21), 2048, 8192, null, 8, null);
                                                                F0(qVar, qVar.B0(i21), 2048, 0, null, 8, null);
                                                            } else if (Intrinsics.g(j0Var, f0Var.h())) {
                                                                F0(qVar, qVar.B0(i21), 2048, 3072, null, 8, null);
                                                            } else if (Intrinsics.g(j0Var, f0Var.G())) {
                                                                F0(qVar, qVar.B0(i21), 2048, 64, null, 8, null);
                                                                F0(qVar, qVar.B0(i21), 2048, 0, null, 8, null);
                                                            } else if (Intrinsics.g(j0Var, f0Var.J())) {
                                                                androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.H());
                                                                androidx.compose.ui.semantics.n.f35988b.getClass();
                                                                if (!(nVar != null && nVar.p() == androidx.compose.ui.semantics.n.f35993g)) {
                                                                    F0(qVar, qVar.B0(i21), 2048, 64, null, 8, null);
                                                                    F0(qVar, qVar.B0(i21), 2048, 0, null, 8, null);
                                                                } else if (Intrinsics.g(androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.J()), Boolean.TRUE)) {
                                                                    AccessibilityEvent accessibilityEventA = qVar.A(qVar.B0(i21), 4);
                                                                    androidx.compose.ui.semantics.z zVarB2 = zVar.b();
                                                                    List list = (List) androidx.compose.ui.semantics.t.a(zVarB2.r(), f0Var.d());
                                                                    String strR = list != null ? androidx.compose.ui.util.e.r(list, ",", null, null, 0, null, null, 62, null) : null;
                                                                    List list2 = (List) androidx.compose.ui.semantics.t.a(zVarB2.r(), f0Var.N());
                                                                    String strR2 = list2 != null ? androidx.compose.ui.util.e.r(list2, ",", null, null, 0, null, null, 62, null) : null;
                                                                    if (strR != null) {
                                                                        accessibilityEventA.setContentDescription(strR);
                                                                        Unit unit2 = Unit.f107790a;
                                                                    }
                                                                    if (strR2 != null) {
                                                                        accessibilityEventA.getText().add(strR2);
                                                                    }
                                                                    qVar.D0(accessibilityEventA);
                                                                } else {
                                                                    F0(qVar, qVar.B0(i21), 2048, 0, null, 8, null);
                                                                }
                                                            } else if (Intrinsics.g(j0Var, f0Var.d())) {
                                                                int iB0 = qVar.B0(i21);
                                                                Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                qVar.E0(iB0, 2048, 4, (List) obj2);
                                                            } else {
                                                                if (!Intrinsics.g(j0Var, f0Var.g())) {
                                                                    jArr3 = jArr4;
                                                                    if (Intrinsics.g(j0Var, f0Var.Q())) {
                                                                        androidx.compose.ui.text.f fVarB0 = qVar.b0(zVar.G());
                                                                        String str2 = "";
                                                                        if (fVarB0 != null) {
                                                                            String strM = fVarB0.m();
                                                                            str2 = "";
                                                                            if (strM != null) {
                                                                                str2 = strM;
                                                                            }
                                                                        }
                                                                        long jR = ((androidx.compose.ui.text.t4) zVar.G().l(f0Var.Q())).r();
                                                                        qVar.D0(qVar.D(qVar.B0(i21), Integer.valueOf((int) (jR >> 32)), Integer.valueOf((int) (jR & 4294967295L)), Integer.valueOf(str2.length()), qVar.g1(str2, 100000)));
                                                                        qVar.H0(zVar.s());
                                                                        Unit unit3 = Unit.f107790a;
                                                                    } else if (Intrinsics.g(j0Var, f0Var.m()) || Intrinsics.g(j0Var, f0Var.U())) {
                                                                        qVar.l0(zVar.u());
                                                                        r4 r4VarA = t4.a(qVar.Q, i21);
                                                                        Intrinsics.m(r4VarA);
                                                                        r4VarA.g((androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.m()));
                                                                        r4VarA.j((androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.U()));
                                                                        qVar.w0(r4VarA);
                                                                        Unit unit4 = Unit.f107790a;
                                                                    } else if (Intrinsics.g(j0Var, f0Var.j())) {
                                                                        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) obj2).booleanValue()) {
                                                                            qVar.D0(qVar.A(qVar.B0(zVar.s()), 8));
                                                                        }
                                                                        F0(qVar, qVar.B0(zVar.s()), 2048, 0, null, 8, null);
                                                                    } else {
                                                                        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
                                                                        if (Intrinsics.g(j0Var, rVar.d())) {
                                                                            List list3 = (List) zVar.G().l(rVar.d());
                                                                            List list4 = (List) androidx.compose.ui.semantics.t.a(s4Var.b(), rVar.d());
                                                                            if (list4 != null) {
                                                                                androidx.collection.s2 s2VarB = androidx.collection.k3.b();
                                                                                int size = list3.size();
                                                                                for (int i38 = 0; i38 < size; i38++) {
                                                                                    s2VarB.C(((androidx.compose.ui.semantics.g) list3.get(i38)).b());
                                                                                }
                                                                                androidx.collection.s2 s2VarB2 = androidx.collection.k3.b();
                                                                                int size2 = list4.size();
                                                                                for (int i39 = 0; i39 < size2; i39++) {
                                                                                    s2VarB2.C(((androidx.compose.ui.semantics.g) list4.get(i39)).b());
                                                                                }
                                                                                zX = !s2VarB.equals(s2VarB2);
                                                                            } else if (!list3.isEmpty()) {
                                                                                zX = true;
                                                                            }
                                                                            Unit unit5 = Unit.f107790a;
                                                                        } else {
                                                                            zX = ((obj2 instanceof androidx.compose.ui.semantics.a) && r.l((androidx.compose.ui.semantics.a) obj2, androidx.compose.ui.semantics.t.a(s4Var.b(), j0Var))) ? false : true;
                                                                            Unit unit6 = Unit.f107790a;
                                                                        }
                                                                    }
                                                                } else if (zVar.G().e(androidx.compose.ui.semantics.r.f36017a.D())) {
                                                                    androidx.compose.ui.text.f fVarB02 = qVar.b0(s4Var.b());
                                                                    if (fVarB02 == null) {
                                                                        fVarB02 = "";
                                                                    }
                                                                    androidx.compose.ui.text.f fVarB03 = qVar.b0(zVar.G());
                                                                    androidx.compose.ui.text.f fVar = fVarB03 != null ? fVarB03 : "";
                                                                    CharSequence charSequenceG1 = qVar.g1(fVar, 100000);
                                                                    int length3 = fVarB02.length();
                                                                    int length4 = fVar.length();
                                                                    int i40 = length3 > length4 ? length4 : length3;
                                                                    int i41 = 0;
                                                                    while (true) {
                                                                        i22 = i40;
                                                                        if (i41 >= i40) {
                                                                            i23 = length4;
                                                                            break;
                                                                        }
                                                                        i23 = length4;
                                                                        if (fVarB02.charAt(i41) != fVar.charAt(i41)) {
                                                                            break;
                                                                        }
                                                                        i41++;
                                                                        i40 = i22;
                                                                        length4 = i23;
                                                                    }
                                                                    int i42 = 0;
                                                                    while (true) {
                                                                        if (i42 >= i22 - i41) {
                                                                            i24 = i42;
                                                                            break;
                                                                        }
                                                                        i24 = i42;
                                                                        if (fVarB02.charAt((length3 - 1) - i42) != fVar.charAt((i23 - 1) - i24)) {
                                                                            break;
                                                                        } else {
                                                                            i42 = i24 + 1;
                                                                        }
                                                                    }
                                                                    int i43 = (length3 - i24) - i41;
                                                                    int i44 = (i23 - i24) - i41;
                                                                    androidx.compose.ui.semantics.s sVarB = s4Var.b();
                                                                    androidx.compose.ui.semantics.f0 f0Var2 = androidx.compose.ui.semantics.f0.f35911a;
                                                                    jArr3 = jArr4;
                                                                    boolean zE = sVarB.e(f0Var2.F());
                                                                    boolean zE2 = zVar.G().e(f0Var2.F());
                                                                    boolean zE3 = s4Var.b().e(f0Var2.g());
                                                                    boolean z11 = zE3 && !zE && zE2;
                                                                    boolean z12 = zE3 && zE && !zE2;
                                                                    if (z11 || z12) {
                                                                        z10 = z11;
                                                                        accessibilityEventD = qVar.D(qVar.B0(i21), 0, 0, Integer.valueOf(i23), charSequenceG1);
                                                                    } else {
                                                                        z10 = z11;
                                                                        accessibilityEventD = qVar.A(qVar.B0(i21), 16);
                                                                        accessibilityEventD.setFromIndex(i41);
                                                                        accessibilityEventD.setRemovedCount(i43);
                                                                        accessibilityEventD.setAddedCount(i44);
                                                                        accessibilityEventD.setBeforeText(fVarB02);
                                                                        accessibilityEventD.getText().add(charSequenceG1);
                                                                    }
                                                                    accessibilityEventD.setClassName("android.widget.EditText");
                                                                    qVar.D0(accessibilityEventD);
                                                                    if (z10 || z12) {
                                                                        long jR2 = ((androidx.compose.ui.text.t4) zVar.G().l(f0Var2.Q())).r();
                                                                        accessibilityEventD.setFromIndex((int) (jR2 >> 32));
                                                                        accessibilityEventD.setToIndex((int) (jR2 & 4294967295L));
                                                                        qVar.D0(accessibilityEventD);
                                                                    }
                                                                    Unit unit7 = Unit.f107790a;
                                                                } else {
                                                                    jArr3 = jArr4;
                                                                    F0(qVar, qVar.B0(i21), 2048, Integer.valueOf(i13), null, 8, null);
                                                                }
                                                                j13 >>= 8;
                                                                i34 = i20 + 1;
                                                                int[] iArr5 = iArr3;
                                                                i32 = i17;
                                                                iArr4 = iArr5;
                                                                i31 = 8;
                                                                i30 = i21;
                                                                i29 = i18;
                                                                arrayList4 = arrayList3;
                                                                i28 = i19;
                                                                jArr4 = jArr3;
                                                            }
                                                        }
                                                        jArr3 = jArr4;
                                                        j13 >>= 8;
                                                        i34 = i20 + 1;
                                                        int[] iArr52 = iArr3;
                                                        i32 = i17;
                                                        iArr4 = iArr52;
                                                        i31 = 8;
                                                        i30 = i21;
                                                        i29 = i18;
                                                        arrayList4 = arrayList3;
                                                        i28 = i19;
                                                        jArr4 = jArr3;
                                                    }
                                                }
                                                int i45 = i32;
                                                iArr3 = iArr4;
                                                i17 = i45;
                                            } else {
                                                int i46 = i32;
                                                iArr3 = iArr4;
                                                i17 = i46;
                                                i18 = i29;
                                            }
                                            i19 = i28;
                                            i20 = i34;
                                            arrayList3 = arrayList4;
                                            jArr3 = jArr4;
                                            i21 = i30;
                                            j13 >>= 8;
                                            i34 = i20 + 1;
                                            int[] iArr522 = iArr3;
                                            i32 = i17;
                                            iArr4 = iArr522;
                                            i31 = 8;
                                            i30 = i21;
                                            i29 = i18;
                                            arrayList4 = arrayList3;
                                            i28 = i19;
                                            jArr4 = jArr3;
                                        }
                                        int i47 = i32;
                                        iArr2 = iArr4;
                                        i16 = i47;
                                        i11 = i29;
                                        i12 = i28;
                                        arrayList2 = arrayList4;
                                        jArr2 = jArr4;
                                        i15 = i30;
                                        if (i33 != i31) {
                                            break;
                                        }
                                    } else {
                                        int i48 = i32;
                                        iArr2 = iArr4;
                                        i16 = i48;
                                        i11 = i29;
                                        i12 = i28;
                                        arrayList2 = arrayList4;
                                        jArr2 = jArr4;
                                        i15 = i30;
                                    }
                                    if (i16 == length2) {
                                        break;
                                    }
                                    int i49 = i16 + 1;
                                    i30 = i15;
                                    iArr4 = iArr2;
                                    jArr5 = jArr6;
                                    arrayList4 = arrayList2;
                                    i28 = i12;
                                    jArr4 = jArr2;
                                    i31 = 8;
                                    i32 = i49;
                                    i29 = i11;
                                }
                            } else {
                                i11 = i29;
                                i12 = i28;
                                zVar = zVarB;
                                arrayList2 = arrayList4;
                                iArr2 = iArr4;
                                jArr2 = jArr4;
                                i15 = i30;
                                zX = false;
                            }
                            if (!zX) {
                                zX = r.x(zVar, s4Var.b());
                            }
                            if (zX) {
                                F0(qVar, qVar.B0(i15), 2048, 0, null, 8, null);
                            }
                        }
                        i14 = 8;
                    } else {
                        i11 = i29;
                        i12 = i28;
                        arrayList2 = arrayList4;
                        iArr2 = iArr4;
                        jArr2 = jArr4;
                        i13 = i25;
                        c10 = c11;
                        i14 = i27;
                    }
                    j11 >>= i14;
                    q0Var2 = q0Var;
                    i27 = i14;
                    i25 = i13;
                    c11 = c10;
                    iArr4 = iArr2;
                    arrayList4 = arrayList2;
                    i28 = i12;
                    jArr4 = jArr2;
                    i29 = i11 + 1;
                    qVar = this;
                }
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr4;
                i10 = i25;
                if (i28 != i27) {
                    return;
                }
            } else {
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr4;
                i10 = i25;
            }
            if (i26 == length) {
                return;
            }
            i26++;
            qVar = this;
            q0Var2 = q0Var;
            i25 = i10;
            iArr4 = iArr;
            arrayList4 = arrayList;
            jArr4 = jArr;
        }
    }

    private final Rect J(androidx.core.view.accessibility.b0 b0Var) {
        Rect rect = new Rect();
        b0Var.t(rect);
        return rect;
    }

    private final void J0(androidx.compose.ui.node.l0 l0Var, androidx.collection.b2 b2Var) {
        androidx.compose.ui.semantics.s sVarX0;
        androidx.compose.ui.node.l0 l0VarP;
        if (l0Var.z() && !this.f35588a.J1().c().containsKey(l0Var)) {
            if (!l0Var.D0().s(8)) {
                l0Var = r.p(l0Var, m.f35636b);
            }
            if (l0Var == null || (sVarX0 = l0Var.x0()) == null) {
                return;
            }
            if (!sVarX0.t() && (l0VarP = r.p(l0Var, l.f35635b)) != null) {
                l0Var = l0VarP;
            }
            int iZ = l0Var.Z();
            if (b2Var.G(iZ)) {
                F0(this, B0(iZ), 2048, 1, null, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.collection.q0<androidx.compose.ui.semantics.b0> K() {
        if (this.f35611x) {
            this.f35611x = false;
            this.f35613z = androidx.compose.ui.semantics.e0.g(this.f35588a.b(), -1, g.f35628b);
            if (g0()) {
                r.z(this.f35613z, this.B, this.C, this.f35588a.getContext().getResources());
            }
        }
        return this.f35613z;
    }

    private final void K0(androidx.compose.ui.node.l0 l0Var) {
        if (l0Var.z() && !this.f35588a.J1().c().containsKey(l0Var)) {
            int iZ = l0Var.Z();
            androidx.compose.ui.semantics.p pVar = (androidx.compose.ui.semantics.p) this.f35603p.n(iZ);
            androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) this.f35604q.n(iZ);
            if (pVar == null && pVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventA = A(iZ, 4096);
            if (pVar != null) {
                accessibilityEventA.setScrollX((int) pVar.c().invoke().floatValue());
                accessibilityEventA.setMaxScrollX((int) pVar.a().invoke().floatValue());
            }
            if (pVar2 != null) {
                accessibilityEventA.setScrollY((int) pVar2.c().invoke().floatValue());
                accessibilityEventA.setMaxScrollY((int) pVar2.a().invoke().floatValue());
            }
            D0(accessibilityEventA);
        }
    }

    private final List<AccessibilityServiceInfo> L() {
        List list = this.f35594g;
        if (list != null) {
            return list;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.f35591d.getEnabledAccessibilityServiceList(-1);
        this.f35594g = enabledAccessibilityServiceList;
        return enabledAccessibilityServiceList;
    }

    private final boolean M0(androidx.compose.ui.semantics.z zVar, int i10, int i11, boolean z10) {
        String strU;
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
        if (sVarG.e(rVar.C()) && r.n(zVar)) {
            Function3 function3 = (Function3) ((androidx.compose.ui.semantics.a) zVar.G().l(rVar.C())).a();
            if (function3 != null) {
                return ((Boolean) function3.r(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
            }
            return false;
        }
        if ((i10 == i11 && i11 == this.f35607t) || (strU = U(zVar)) == null) {
            return false;
        }
        if (i10 < 0 || i10 != i11 || i11 > strU.length()) {
            i10 = -1;
        }
        this.f35607t = i10;
        boolean z11 = strU.length() > 0;
        D0(D(B0(zVar.s()), z11 ? Integer.valueOf(this.f35607t) : null, z11 ? Integer.valueOf(this.f35607t) : null, z11 ? Integer.valueOf(strU.length()) : null, strU));
        H0(zVar.s());
        return true;
    }

    private final void N0(androidx.compose.ui.semantics.z zVar, androidx.core.view.accessibility.b0 b0Var) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        if (sVarG.e(f0Var.h())) {
            b0Var.q1(true);
            b0Var.w1((CharSequence) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.h()));
        }
    }

    private final Handler O() {
        return androidx.compose.ui.f.f32018j ? this.f35588a.getHandler() : this.f35596i;
    }

    private static /* synthetic */ void P() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void R() {
    }

    private final void R0(androidx.core.view.accessibility.b0 b0Var, androidx.compose.ui.semantics.z zVar) {
        if (zVar.E().L()) {
            b0Var.r2(false);
        }
    }

    private final String U(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.text.f fVar;
        if (zVar == null) {
            return null;
        }
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        if (sVarG.e(f0Var.d())) {
            return androidx.compose.ui.util.e.r((List) zVar.G().l(f0Var.d()), ",", null, null, 0, null, null, 62, null);
        }
        if (zVar.G().e(f0Var.g())) {
            androidx.compose.ui.text.f fVarB0 = b0(zVar.G());
            if (fVarB0 != null) {
                return fVarB0.m();
            }
            return null;
        }
        List list = (List) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.N());
        if (list == null || (fVar = (androidx.compose.ui.text.f) CollectionsKt.L2(list)) == null) {
            return null;
        }
        return fVar.m();
    }

    private final b.f V(androidx.compose.ui.semantics.z zVar, int i10) {
        String strU;
        androidx.compose.ui.text.m4 m4VarC;
        if (zVar == null || (strU = U(zVar)) == null || strU.length() == 0) {
            return null;
        }
        if (i10 == 1) {
            b.C0263b c0263bA = b.C0263b.f35123e.a(this.f35588a.getContext().getResources().getConfiguration().locale);
            c0263bA.e(strU);
            return c0263bA;
        }
        if (i10 == 2) {
            b.g gVarA = b.g.f35144e.a(this.f35588a.getContext().getResources().getConfiguration().locale);
            gVarA.e(strU);
            return gVarA;
        }
        if (i10 != 4) {
            if (i10 == 8) {
                b.e eVarA = b.e.f35141d.a();
                eVarA.e(strU);
                return eVarA;
            }
            if (i10 != 16) {
                return null;
            }
        }
        if (!zVar.G().e(androidx.compose.ui.semantics.r.f36017a.i()) || (m4VarC = t4.c(zVar.G())) == null) {
            return null;
        }
        if (i10 == 4) {
            b.c cVarA = b.c.f35127e.a();
            cVarA.j(strU, m4VarC);
            return cVarA;
        }
        b.d dVarA = b.d.f35133g.a();
        dVarA.j(strU, m4VarC, zVar);
        return dVarA;
    }

    private final void V0(androidx.compose.ui.semantics.z zVar, androidx.core.view.accessibility.b0 b0Var) {
        androidx.compose.ui.text.f fVarU = r.u(zVar);
        b0Var.f2(fVarU != null ? e1(fVarU) : null);
    }

    private final Rect W0(androidx.compose.ui.graphics.y3 y3Var, float f10, float f11) {
        if ((y3Var instanceof y3.b) || (y3Var instanceof y3.c)) {
            return X0(y3Var.a(), f10, f11);
        }
        return null;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void X() {
    }

    private final Rect X0(o0.j jVar, float f10, float f11) {
        return new Rect((int) (jVar.t() + f10), (int) (jVar.B() + f11), (int) (jVar.x() + f10), (int) (jVar.j() + f11));
    }

    static /* synthetic */ Rect Y0(q qVar, o0.j jVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        return qVar.X0(jVar, f10, f11);
    }

    private final Rect Z0(float f10, float f11, float f12, float f13) {
        long jG = this.f35588a.G((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
        long jG2 = this.f35588a.G((((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32));
        int i10 = (int) (jG >> 32);
        int i11 = (int) (jG2 >> 32);
        int i12 = (int) (jG & 4294967295L);
        int i13 = (int) (jG2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.floor(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13))));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[LOOP:0: B:5:0x001c->B:37:0x0089, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e A[EDGE_INSN: B:50:0x008e->B:38:0x008e BREAK  A[LOOP:0: B:5:0x001c->B:37:0x0089], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final o0.j a0(androidx.compose.ui.semantics.z zVar, Rect rect, androidx.compose.ui.graphics.j5 j5Var) {
        g0.d dVarZ;
        h hVar = new h(j5Var);
        androidx.compose.ui.node.l0 l0VarU = zVar.u();
        androidx.compose.ui.node.k1 k1VarD0 = l0VarU.D0();
        Object obj = null;
        if ((androidx.compose.ui.node.k1.c(k1VarD0) & 8) != 0) {
            g0.d dVarL = k1VarD0.l();
            loop0: while (true) {
                if (dVarL == null) {
                    break;
                }
                if ((dVarL.Eb() & 8) != 0) {
                    g0.d dVarB = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarB != null) {
                        if (dVarB instanceof androidx.compose.ui.node.k2) {
                            ((androidx.compose.ui.node.k2) dVarB).w0(hVar);
                            if (hVar.a()) {
                                obj = dVarB;
                                break loop0;
                            }
                        } else if ((dVarB.Eb() & 8) != 0 && (dVarB instanceof androidx.compose.ui.node.m)) {
                            int i10 = 0;
                            for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarB).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                if ((dVarJc.Eb() & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarB = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarB != null) {
                                            dVar.add(dVarB);
                                            dVarB = null;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarB = androidx.compose.ui.node.k.b(dVar);
                    }
                    if ((dVarL.yb() & 8) != 0) {
                        break;
                    }
                    dVarL = dVarL.zb();
                } else if ((dVarL.yb() & 8) != 0) {
                }
            }
        }
        androidx.compose.ui.node.k2 k2Var = (androidx.compose.ui.node.k2) obj;
        if (k2Var == null || (dVarZ = k2Var.z()) == null || !dVarZ.Lb()) {
            return androidx.compose.ui.layout.k0.d(l0VarU.H0(), false);
        }
        androidx.compose.ui.layout.j0 j0VarX = androidx.compose.ui.node.k.x(k2Var);
        o0.j jVarC0 = androidx.compose.ui.layout.k0.f(j0VarX).c0(j0VarX, false);
        return a1(Z0(jVarC0.t(), jVarC0.B(), jVarC0.x(), jVarC0.j()), rect);
    }

    private final o0.j a1(Rect rect, Rect rect2) {
        float f10 = rect.left - rect2.left;
        float f11 = rect.top - rect2.top;
        return new o0.j(f10, f11, rect.width() + f10, rect.height() + f11);
    }

    private final androidx.compose.ui.text.f b0(androidx.compose.ui.semantics.s sVar) {
        return (androidx.compose.ui.text.f) androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.f0.f35911a.g());
    }

    private final float[] b1(androidx.compose.ui.graphics.y3 y3Var) {
        if (!(y3Var instanceof y3.c)) {
            return null;
        }
        y3.c cVar = (y3.c) y3Var;
        return new float[]{Float.intBitsToFloat((int) (cVar.b().t() >> 32)), Float.intBitsToFloat((int) (cVar.b().t() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().u() >> 32)), Float.intBitsToFloat((int) (cVar.b().u() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().o() >> 32)), Float.intBitsToFloat((int) (cVar.b().o() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().n() >> 32)), Float.intBitsToFloat((int) (cVar.b().n() & 4294967295L))};
    }

    private final Region c1(androidx.compose.ui.graphics.y3 y3Var, float f10, float f11) {
        if (!(y3Var instanceof y3.a)) {
            return null;
        }
        y3.a aVar = (y3.a) y3Var;
        Region region = new Region(Y0(this, aVar.a().S(f10, f11), 0.0f, 0.0f, 3, null));
        Region region2 = new Region();
        androidx.compose.ui.graphics.d4 d4VarB = aVar.b();
        if (!(d4VarB instanceof androidx.compose.ui.graphics.v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path pathY = ((androidx.compose.ui.graphics.v0) d4VarB).Y();
        pathY.offset(f10, f11);
        region2.setPath(pathY, region);
        return region2;
    }

    private final RectF d1(androidx.compose.ui.semantics.z zVar, o0.j jVar) {
        if (zVar == null) {
            return null;
        }
        o0.j jVarT = jVar.T(zVar.y());
        o0.j jVarM = zVar.m();
        o0.j jVarK = jVarT.R(jVarM) ? jVarT.K(jVarM) : null;
        if (jVarK == null) {
            return null;
        }
        AndroidComposeView androidComposeView = this.f35588a;
        float fT = jVarK.t();
        long jG = androidComposeView.G((((long) Float.floatToRawIntBits(jVarK.B())) & 4294967295L) | (((long) Float.floatToRawIntBits(fT)) << 32));
        long jG2 = this.f35588a.G((((long) Float.floatToRawIntBits(jVarK.x())) << 32) | (((long) Float.floatToRawIntBits(jVarK.j())) & 4294967295L));
        int i10 = (int) (jG >> 32);
        int i11 = (int) (jG2 >> 32);
        int i12 = (int) (jG & 4294967295L);
        int i13 = (int) (jG2 & 4294967295L);
        return new RectF(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)));
    }

    private final boolean e0(int i10) {
        return this.f35598k == i10;
    }

    private final SpannableString e1(androidx.compose.ui.text.f fVar) {
        return (SpannableString) g1(androidx.compose.ui.text.platform.a.b(fVar, this.f35588a.a(), this.f35588a.s0(), this.F), 100000);
    }

    private final boolean f0(androidx.compose.ui.semantics.z zVar) {
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        return !sVarG.e(f0Var.d()) && zVar.G().e(f0Var.g());
    }

    private final boolean f1(androidx.compose.ui.semantics.z zVar, int i10, boolean z10, boolean z11) {
        int I;
        int i11;
        int iS = zVar.s();
        Integer num = this.f35608u;
        if (num == null || iS != num.intValue()) {
            this.f35607t = -1;
            this.f35608u = Integer.valueOf(zVar.s());
        }
        String strU = U(zVar);
        boolean z12 = false;
        if (strU != null && strU.length() != 0) {
            b.f fVarV = V(zVar, i10);
            if (fVarV == null) {
                return false;
            }
            int iH = H(zVar);
            if (iH == -1) {
                iH = z10 ? 0 : strU.length();
            }
            int[] iArrA = z10 ? fVarV.a(iH) : fVarV.b(iH);
            if (iArrA == null) {
                return false;
            }
            int i12 = iArrA[0];
            z12 = true;
            int i13 = iArrA[1];
            if (z11 && f0(zVar)) {
                I = I(zVar);
                if (I == -1) {
                    I = z10 ? i12 : i13;
                }
                i11 = z10 ? i13 : i12;
            } else {
                I = z10 ? i13 : i12;
                i11 = I;
            }
            this.f35612y = new e(zVar, z10 ? 256 : 512, i10, i12, i13, SystemClock.uptimeMillis());
            M0(zVar, I, i11, true);
        }
        return z12;
    }

    private final <T extends CharSequence> T g1(T t10, @androidx.annotation.g0(from = 1) int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (t10 == null || t10.length() == 0 || t10.length() <= i10) {
            return t10;
        }
        int i11 = i10 - 1;
        if (Character.isHighSurrogate(t10.charAt(i11)) && Character.isLowSurrogate(t10.charAt(i10))) {
            i10 = i11;
        }
        T t11 = (T) t10.subSequence(0, i10);
        Intrinsics.n(t11, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return t11;
    }

    private final boolean h0() {
        Boolean bool = this.f35595h;
        if (Intrinsics.g(bool, Boolean.TRUE)) {
            return true;
        }
        if (Intrinsics.g(bool, Boolean.FALSE)) {
            return false;
        }
        return androidx.core.view.accessibility.c.e(this.f35591d);
    }

    private final void h1(int i10) {
        int i11 = this.f35589b;
        if (i11 == i10) {
            return;
        }
        this.f35589b = i10;
        F0(this, i10, 128, null, null, 12, null);
        F0(this, i11, 256, null, null, 12, null);
    }

    private final boolean i0() {
        if (this.f35592e) {
            return true;
        }
        return this.f35591d.isEnabled() && this.f35591d.isTouchExplorationEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i1() {
        long j10;
        long j11;
        long j12;
        long j13;
        androidx.compose.ui.semantics.s sVarB;
        androidx.collection.b2 b2Var = new androidx.collection.b2(0, 1, null);
        androidx.collection.b2 b2Var2 = this.A;
        int[] iArr = b2Var2.f6188b;
        long[] jArr = b2Var2.f6187a;
        int length = jArr.length - 2;
        long j14 = 128;
        long j15 = 255;
        char c10 = 7;
        long j16 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j17 = jArr[i10];
                int[] iArr2 = iArr;
                if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j17 & j15) < j14) {
                            j12 = j14;
                            int i13 = iArr2[(i10 << 3) + i12];
                            androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) K().n(i13);
                            androidx.compose.ui.semantics.z zVarB = b0Var != null ? b0Var.b() : null;
                            if (zVarB != null) {
                                j13 = j15;
                                if (!zVarB.G().e(androidx.compose.ui.semantics.f0.f35911a.E())) {
                                }
                            } else {
                                j13 = j15;
                            }
                            b2Var.G(i13);
                            s4 s4Var = (s4) this.G.n(i13);
                            G0(i13, 32, (s4Var == null || (sVarB = s4Var.b()) == null) ? null : (String) androidx.compose.ui.semantics.t.a(sVarB, androidx.compose.ui.semantics.f0.f35911a.E()));
                        } else {
                            j12 = j14;
                            j13 = j15;
                        }
                        j17 >>= 8;
                        i12++;
                        j14 = j12;
                        j15 = j13;
                    }
                    j10 = j14;
                    j11 = j15;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    j10 = j14;
                    j11 = j15;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                iArr = iArr2;
                j14 = j10;
                j15 = j11;
            }
        } else {
            j10 = 128;
            j11 = 255;
        }
        this.A.Y(b2Var);
        this.G.P();
        androidx.collection.q0<androidx.compose.ui.semantics.b0> q0VarK = K();
        int[] iArr3 = q0VarK.f6156b;
        Object[] objArr = q0VarK.f6157c;
        long[] jArr2 = q0VarK.f6155a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i14 = 0;
            while (true) {
                long j18 = jArr2[i14];
                if ((((~j18) << c10) & j18 & j16) != j16) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j18 & j11) < j10) {
                            int i17 = (i14 << 3) + i16;
                            int i18 = iArr3[i17];
                            androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) objArr[i17];
                            androidx.compose.ui.semantics.s sVarG = b0Var2.b().G();
                            androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
                            if (sVarG.e(f0Var.E()) && this.A.G(i18)) {
                                G0(i18, 16, (String) b0Var2.b().G().l(f0Var.E()));
                            }
                            this.G.j0(i18, new s4(b0Var2.b(), K()));
                        }
                        j18 >>= 8;
                    }
                    if (i15 != 8) {
                        break;
                    }
                    if (i14 == length2) {
                        break;
                    }
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                }
            }
        }
        this.H = new s4(this.f35588a.b().e(), K());
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x001a -> B:8:0x001b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:8:0x001b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @kotlin.Deprecated(message = "This method is deprecated. Use scrollOntoScreen instead.")
    private final boolean j0(androidx.compose.ui.semantics.z r9) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.q.j0(androidx.compose.ui.semantics.z):boolean");
    }

    private static final float k0(float f10, float f11) {
        if (Math.signum(f10) == Math.signum(f11)) {
            return Math.abs(f10) < Math.abs(f11) ? f10 : f11;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(androidx.compose.ui.node.l0 l0Var) {
        if (this.f35609v.add(l0Var)) {
            this.f35610w.n(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o0(int i10, int i11, Bundle bundle) {
        androidx.compose.ui.semantics.z zVarB;
        Function0 function0;
        Function0 function02;
        Function0 function03;
        Function0 function04;
        float f10;
        int iD;
        Float f11;
        Function0 function05;
        float fIntBitsToFloat;
        Function0 function06;
        Function0 function07;
        Function0 function08;
        Function0 function09;
        Function0 function010;
        Function0 function011;
        Function1 function1;
        androidx.compose.ui.semantics.a aVar;
        Function1 function12;
        Function0 function012;
        CharSequence charSequence;
        List list;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) K().n(i10);
        if (b0Var == null || (zVarB = b0Var.b()) == null) {
            return false;
        }
        androidx.compose.ui.semantics.s sVarG = zVarB.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        Object objA = androidx.compose.ui.semantics.t.a(sVarG, f0Var.y());
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.g(objA, bool) && !h0()) {
            return false;
        }
        if (i11 == 64) {
            return u0(i10);
        }
        if (i11 == 128) {
            return z(i10);
        }
        if (i11 == 256 || i11 == 512) {
            if (bundle == null) {
                return false;
            }
            return f1(zVarB, bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"), i11 == 256, bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"));
        }
        if (i11 == 16384) {
            androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.c());
            if (aVar2 == null || (function0 = (Function0) aVar2.a()) == null) {
                return false;
            }
            return ((Boolean) function0.invoke()).booleanValue();
        }
        if (i11 == 131072) {
            boolean zM0 = M0(zVarB, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
            if (zM0) {
                F0(this, B0(zVarB.s()), 0, null, null, 12, null);
            }
            return zM0;
        }
        if (!r.n(zVarB)) {
            return false;
        }
        if (i11 == 1) {
            if (this.f35588a.isInTouchMode()) {
                this.f35588a.requestFocusFromTouch();
            }
            androidx.compose.ui.semantics.a aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.x());
            if (aVar3 == null || (function02 = (Function0) aVar3.a()) == null) {
                return false;
            }
            return ((Boolean) function02.invoke()).booleanValue();
        }
        if (i11 == 2) {
            if (!Intrinsics.g(androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.j()), bool)) {
                return false;
            }
            androidx.compose.ui.focus.y yVarY = this.f35588a.Y();
            androidx.compose.ui.focus.h.f32076b.getClass();
            yVarY.s(false, true, true, androidx.compose.ui.focus.h.c());
            return true;
        }
        Boolean bool2 = null;
        switch (i11) {
            case 16:
                androidx.compose.ui.semantics.a aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.m());
                if (aVar4 != null && (function03 = (Function0) aVar4.a()) != null) {
                    bool2 = (Boolean) function03.invoke();
                }
                F0(this, i10, 1, null, null, 12, null);
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return false;
            case 32:
                androidx.compose.ui.semantics.a aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.p());
                if (aVar5 == null || (function04 = (Function0) aVar5.a()) == null) {
                    return false;
                }
                return ((Boolean) function04.invoke()).booleanValue();
            case 4096:
            case 8192:
                break;
            case 32768:
                androidx.compose.ui.semantics.a aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.u());
                if (aVar6 == null || (function07 = (Function0) aVar6.a()) == null) {
                    return false;
                }
                return ((Boolean) function07.invoke()).booleanValue();
            case 65536:
                androidx.compose.ui.semantics.a aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.e());
                if (aVar7 == null || (function08 = (Function0) aVar7.a()) == null) {
                    return false;
                }
                return ((Boolean) function08.invoke()).booleanValue();
            case 262144:
                androidx.compose.ui.semantics.a aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.g());
                if (aVar8 == null || (function09 = (Function0) aVar8.a()) == null) {
                    return false;
                }
                return ((Boolean) function09.invoke()).booleanValue();
            case 524288:
                androidx.compose.ui.semantics.a aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.b());
                if (aVar9 == null || (function010 = (Function0) aVar9.a()) == null) {
                    return false;
                }
                return ((Boolean) function010.invoke()).booleanValue();
            case 1048576:
                androidx.compose.ui.semantics.a aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.f());
                if (aVar10 == null || (function011 = (Function0) aVar10.a()) == null) {
                    return false;
                }
                return ((Boolean) function011.invoke()).booleanValue();
            case 2097152:
                String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                androidx.compose.ui.semantics.a aVar11 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.D());
                if (aVar11 == null || (function1 = (Function1) aVar11.a()) == null) {
                    return false;
                }
                if (string == null) {
                    string = "";
                }
                return ((Boolean) function1.invoke(new androidx.compose.ui.text.f(string, null, 2, null))).booleanValue();
            case R.id.accessibilityActionShowOnScreen:
                return androidx.compose.ui.f.f32016h ? z0(zVarB) : j0(zVarB);
            case R.id.accessibilityActionSetProgress:
                if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.B())) == null || (function12 = (Function1) aVar.a()) == null) {
                    return false;
                }
                return ((Boolean) function12.invoke(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
            case R.id.accessibilityActionImeEnter:
                androidx.compose.ui.semantics.a aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.o());
                if (aVar12 == null || (function012 = (Function0) aVar12.a()) == null) {
                    return false;
                }
                return ((Boolean) function012.invoke()).booleanValue();
            default:
                switch (i11) {
                    case R.id.accessibilityActionScrollUp:
                    case R.id.accessibilityActionScrollLeft:
                    case R.id.accessibilityActionScrollDown:
                    case R.id.accessibilityActionScrollRight:
                        break;
                    default:
                        switch (i11) {
                            case R.id.accessibilityActionPageUp:
                                androidx.compose.ui.semantics.a aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.t());
                                if (aVar13 != null && (r1 = (Function0) aVar13.a()) != null) {
                                    break;
                                }
                                break;
                            case R.id.accessibilityActionPageDown:
                                androidx.compose.ui.semantics.a aVar14 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.q());
                                if (aVar14 != null && (r1 = (Function0) aVar14.a()) != null) {
                                    break;
                                }
                                break;
                            case R.id.accessibilityActionPageLeft:
                                androidx.compose.ui.semantics.a aVar15 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.r());
                                if (aVar15 != null && (r1 = (Function0) aVar15.a()) != null) {
                                    break;
                                }
                                break;
                            case R.id.accessibilityActionPageRight:
                                androidx.compose.ui.semantics.a aVar16 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.s());
                                if (aVar16 != null && (r1 = (Function0) aVar16.a()) != null) {
                                    break;
                                }
                                break;
                            default:
                                androidx.collection.q3 q3Var = (androidx.collection.q3) this.f35605r.g(i10);
                                if (q3Var != null && (charSequence = (CharSequence) q3Var.g(i11)) != null && (list = (List) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.d())) != null) {
                                    int size = list.size();
                                    for (int i12 = 0; i12 < size; i12++) {
                                        androidx.compose.ui.semantics.g gVar = (androidx.compose.ui.semantics.g) list.get(i12);
                                        if (Intrinsics.g(gVar.b(), charSequence)) {
                                        }
                                        break;
                                    }
                                    break;
                                }
                                break;
                        }
                        break;
                }
                return false;
        }
        boolean z10 = i11 == 4096;
        boolean z11 = i11 == 8192;
        boolean z12 = i11 == 16908345;
        boolean z13 = i11 == 16908347;
        boolean z14 = i11 == 16908344;
        boolean z15 = i11 == 16908346;
        boolean z16 = z12 || z13 || z10 || z11;
        boolean z17 = z14 || z15 || z10 || z11;
        if (z10 || z11) {
            androidx.compose.ui.semantics.m mVar = (androidx.compose.ui.semantics.m) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.G());
            androidx.compose.ui.semantics.a aVar17 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), androidx.compose.ui.semantics.r.f36017a.B());
            if (mVar != null && aVar17 != null) {
                float fFloatValue = mVar.c().e().floatValue();
                float fFloatValue2 = mVar.c().B().floatValue();
                if (fFloatValue < fFloatValue2) {
                    fFloatValue = fFloatValue2;
                }
                float fFloatValue3 = mVar.c().B().floatValue();
                float fFloatValue4 = mVar.c().e().floatValue();
                if (fFloatValue3 > fFloatValue4) {
                    fFloatValue3 = fFloatValue4;
                }
                if (mVar.d() > 0) {
                    f10 = fFloatValue - fFloatValue3;
                    iD = mVar.d() + 1;
                } else {
                    f10 = fFloatValue - fFloatValue3;
                    iD = 20;
                }
                float f12 = f10 / iD;
                if (z11) {
                    f12 = -f12;
                }
                Function1 function13 = (Function1) aVar17.a();
                if (function13 != null) {
                    return ((Boolean) function13.invoke(Float.valueOf(mVar.b() + f12))).booleanValue();
                }
                return false;
            }
        }
        long jZ = androidx.compose.ui.layout.k0.a(((androidx.compose.ui.node.l0) zVarB.t()).X()).z();
        Float fB = t4.b(zVarB.G());
        androidx.compose.ui.semantics.s sVarG2 = zVarB.G();
        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
        androidx.compose.ui.semantics.a aVar18 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVarG2, rVar.y());
        if (aVar18 == null) {
            return false;
        }
        androidx.compose.ui.semantics.p pVar = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.m());
        if (pVar == null || !z16) {
            f11 = fB;
        } else {
            if (fB != null) {
                fIntBitsToFloat = fB.floatValue();
                f11 = fB;
            } else {
                f11 = fB;
                fIntBitsToFloat = Float.intBitsToFloat((int) (jZ >> 32));
            }
            if (z12 || z11) {
                fIntBitsToFloat = -fIntBitsToFloat;
            }
            if (pVar.b()) {
                fIntBitsToFloat = -fIntBitsToFloat;
            }
            if (r.v(zVarB) && (z12 || z13)) {
                fIntBitsToFloat = -fIntBitsToFloat;
            }
            if (p0(pVar, fIntBitsToFloat)) {
                if (!zVarB.G().e(rVar.r()) && !zVarB.G().e(rVar.s())) {
                    Function2 function2 = (Function2) aVar18.a();
                    if (function2 != null) {
                        return ((Boolean) function2.invoke(Float.valueOf(fIntBitsToFloat), Float.valueOf(0.0f))).booleanValue();
                    }
                    return false;
                }
                androidx.compose.ui.semantics.a aVar19 = fIntBitsToFloat > 0.0f ? (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), rVar.s()) : (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), rVar.r());
                if (aVar19 == null || (function06 = (Function0) aVar19.a()) == null) {
                    return false;
                }
                return ((Boolean) function06.invoke()).booleanValue();
            }
        }
        androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.U());
        if (pVar2 != null && z17) {
            float fFloatValue5 = f11 != null ? f11.floatValue() : Float.intBitsToFloat((int) (4294967295L & jZ));
            if (z14 || z11) {
                fFloatValue5 = -fFloatValue5;
            }
            if (pVar2.b()) {
                fFloatValue5 = -fFloatValue5;
            }
            if (p0(pVar2, fFloatValue5)) {
                if (!zVarB.G().e(rVar.t()) && !zVarB.G().e(rVar.q())) {
                    Function2 function22 = (Function2) aVar18.a();
                    if (function22 != null) {
                        return ((Boolean) function22.invoke(Float.valueOf(0.0f), Float.valueOf(fFloatValue5))).booleanValue();
                    }
                    return false;
                }
                androidx.compose.ui.semantics.a aVar20 = fFloatValue5 > 0.0f ? (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), rVar.q()) : (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVarB.G(), rVar.t());
                if (aVar20 != null && (function05 = (Function0) aVar20.a()) != null) {
                    return ((Boolean) function05.invoke()).booleanValue();
                }
            }
        }
        return false;
    }

    private static final boolean p0(androidx.compose.ui.semantics.p pVar, float f10) {
        if (f10 >= 0.0f || pVar.c().invoke().floatValue() <= 0.0f) {
            return f10 > 0.0f && pVar.c().invoke().floatValue() < pVar.a().invoke().floatValue();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0606  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q0(int i10, androidx.core.view.accessibility.b0 b0Var, androidx.compose.ui.semantics.z zVar) {
        View viewD;
        String strA;
        androidx.compose.ui.semantics.z zVarX;
        int iR;
        boolean zBooleanValue;
        androidx.compose.ui.semantics.z zVarB;
        androidx.compose.ui.semantics.s sVarR;
        Resources resources = this.f35588a.getContext().getResources();
        b0Var.k1("android.view.View");
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        if (sVarG.e(f0Var.g())) {
            b0Var.k1("android.widget.EditText");
        }
        if (zVar.G().e(f0Var.N())) {
            b0Var.k1("android.widget.TextView");
        }
        androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var.H());
        if (nVar != null) {
            if (zVar.H() || zVar.B().isEmpty()) {
                androidx.compose.ui.semantics.n.f35988b.getClass();
                if (nVar.p() == androidx.compose.ui.semantics.n.f35993g) {
                    b0Var.X1(resources.getString(i0.c.f33555s));
                } else if (nVar.p() == androidx.compose.ui.semantics.n.f35991e) {
                    b0Var.X1(resources.getString(i0.c.f33554r));
                } else {
                    CharSequence charSequenceE = t4.e(nVar.p());
                    if (nVar.p() != androidx.compose.ui.semantics.n.f35994h || zVar.L() || zVar.G().t()) {
                        b0Var.k1(charSequenceE);
                    }
                }
            }
            Unit unit = Unit.f107790a;
        }
        b0Var.P1(this.f35588a.getContext().getPackageName());
        b0Var.D1(androidx.compose.ui.semantics.e0.o(zVar));
        boolean zH0 = h0();
        List<androidx.compose.ui.semantics.z> listB = zVar.B();
        int size = listB.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.semantics.z zVar2 = listB.get(i12);
            if (K().e(zVar2.s())) {
                View view = (AndroidViewHolder) this.f35588a.J1().c().get(zVar2.u());
                if (zVar2.s() != -1) {
                    if (view != null) {
                        b0Var.c(view);
                    } else {
                        androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) K().n(zVar2.s());
                        boolean zG = (b0Var2 == null || (zVarB = b0Var2.b()) == null || (sVarR = zVarB.r()) == null) ? false : Intrinsics.g(androidx.compose.ui.semantics.t.a(sVarR, androidx.compose.ui.semantics.f0.f35911a.y()), Boolean.TRUE);
                        if (zH0 || !zG) {
                            b0Var.d(this.f35588a, zVar2.s());
                        }
                    }
                    this.L.k0(zVar2.s(), i11);
                    i11++;
                }
            }
        }
        boolean z10 = true;
        if (i10 == this.f35598k) {
            b0Var.b1(true);
            b0Var.b(b0.a.f43791m);
        } else {
            b0Var.b1(false);
            b0Var.b(b0.a.f43790l);
        }
        V0(zVar, b0Var);
        N0(zVar, b0Var);
        b0Var.e2(r.t(zVar, resources));
        b0Var.i1(r.s(zVar));
        androidx.compose.ui.semantics.s sVarG2 = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var2 = androidx.compose.ui.semantics.f0.f35911a;
        x0.a aVar = (x0.a) androidx.compose.ui.semantics.t.a(sVarG2, f0Var2.S());
        if (aVar != null) {
            if (aVar == x0.a.On) {
                b0Var.j1(true);
            } else if (aVar == x0.a.Off) {
                b0Var.j1(false);
            }
            Unit unit2 = Unit.f107790a;
        }
        Boolean bool = (Boolean) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var2.J());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            androidx.compose.ui.semantics.n.f35988b.getClass();
            int i13 = androidx.compose.ui.semantics.n.f35993g;
            if (nVar != null && nVar.p() == i13) {
                b0Var.a2(zBooleanValue2);
            } else {
                b0Var.j1(zBooleanValue2);
            }
            Unit unit3 = Unit.f107790a;
        }
        if (!zVar.G().t() || zVar.B().isEmpty()) {
            List list = (List) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var2.d());
            b0Var.p1(list != null ? (String) CollectionsKt.L2(list) : null);
        }
        String str = (String) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var2.M());
        if (str != null) {
            androidx.compose.ui.semantics.z zVarX2 = zVar;
            while (true) {
                if (zVarX2 == null) {
                    zBooleanValue = false;
                    break;
                }
                androidx.compose.ui.semantics.s sVarG3 = zVarX2.G();
                androidx.compose.ui.semantics.g0 g0Var = androidx.compose.ui.semantics.g0.f35955a;
                if (sVarG3.e(g0Var.b())) {
                    zBooleanValue = ((Boolean) zVarX2.G().l(g0Var.b())).booleanValue();
                    break;
                }
                zVarX2 = zVarX2.x();
            }
            if (zBooleanValue) {
                b0Var.q2(str);
            }
        }
        androidx.compose.ui.semantics.s sVarG4 = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var3 = androidx.compose.ui.semantics.f0.f35911a;
        if (((Unit) androidx.compose.ui.semantics.t.a(sVarG4, f0Var3.k())) != null) {
            b0Var.B1(true);
            Unit unit4 = Unit.f107790a;
        }
        if (((Unit) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var3.P())) != null) {
            b0Var.g2(true);
            Unit unit5 = Unit.f107790a;
        }
        if (i10 != -1 && (iR = this.L.r(zVar.s(), -1)) != -1) {
            b0Var.t1(iR);
            Unit unit6 = Unit.f107790a;
        }
        b0Var.T1(zVar.G().e(f0Var3.F()));
        Object objA = androidx.compose.ui.semantics.t.a(zVar.G(), f0Var3.w());
        Boolean bool2 = Boolean.TRUE;
        b0Var.u1(Intrinsics.g(objA, bool2));
        Integer num = (Integer) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var3.D());
        b0Var.L1(num != null ? num.intValue() : -1);
        b0Var.v1(r.n(zVar));
        b0Var.y1(zVar.G().e(f0Var3.j()));
        if (b0Var.z0()) {
            b0Var.z1(((Boolean) zVar.G().l(f0Var3.j())).booleanValue());
            if (b0Var.A0()) {
                b0Var.a(2);
                this.f35599l = i10;
            } else {
                b0Var.a(1);
            }
        }
        b0Var.r2(!androidx.compose.ui.semantics.e0.m(zVar));
        if (androidx.compose.ui.l.f34033j) {
            if (zVar.H()) {
                zVarX = zVar.x();
                Intrinsics.m(zVarX);
            } else {
                zVarX = zVar;
            }
            R0(b0Var, zVarX);
        }
        androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var3.C());
        if (kVar != null) {
            int i14 = kVar.i();
            androidx.compose.ui.semantics.k.f35977b.getClass();
            if (!(i14 == androidx.compose.ui.semantics.k.f35978c)) {
                int i15 = i14 == androidx.compose.ui.semantics.k.f35979d ? 2 : 1;
                b0Var.J1(i15);
                Unit unit7 = Unit.f107790a;
            }
        }
        b0Var.l1(false);
        androidx.compose.ui.semantics.s sVarG5 = zVar.G();
        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
        androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVarG5, rVar.m());
        if (aVar2 != null) {
            boolean zG2 = Intrinsics.g(androidx.compose.ui.semantics.t.a(zVar.G(), f0Var3.J()), bool2);
            androidx.compose.ui.semantics.n.f35988b.getClass();
            if (!(nVar != null && nVar.p() == androidx.compose.ui.semantics.n.f35993g)) {
                boolean z11 = nVar != null && nVar.p() == androidx.compose.ui.semantics.n.f35992f;
                b0Var.l1(!z11 || (z11 && !zG2));
                if (r.n(zVar) && b0Var.s0()) {
                    b0Var.b(new b0.a(16, aVar2.b()));
                }
                Unit unit8 = Unit.f107790a;
            }
        }
        b0Var.K1(false);
        androidx.compose.ui.semantics.a aVar3 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.p());
        if (aVar3 != null) {
            b0Var.K1(true);
            if (r.n(zVar)) {
                b0Var.b(new b0.a(32, aVar3.b()));
            }
            Unit unit9 = Unit.f107790a;
        }
        androidx.compose.ui.semantics.a aVar4 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.c());
        if (aVar4 != null) {
            b0Var.b(new b0.a(16384, aVar4.b()));
            Unit unit10 = Unit.f107790a;
        }
        if (r.n(zVar)) {
            androidx.compose.ui.semantics.a aVar5 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.D());
            if (aVar5 != null) {
                b0Var.b(new b0.a(2097152, aVar5.b()));
                Unit unit11 = Unit.f107790a;
            }
            androidx.compose.ui.semantics.a aVar6 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.o());
            if (aVar6 != null) {
                b0Var.b(new b0.a(R.id.accessibilityActionImeEnter, aVar6.b()));
                Unit unit12 = Unit.f107790a;
            }
            androidx.compose.ui.semantics.a aVar7 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.e());
            if (aVar7 != null) {
                b0Var.b(new b0.a(65536, aVar7.b()));
                Unit unit13 = Unit.f107790a;
            }
            androidx.compose.ui.semantics.a aVar8 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.u());
            if (aVar8 != null) {
                if (b0Var.A0() && this.f35588a.L1().c()) {
                    b0Var.b(new b0.a(32768, aVar8.b()));
                }
                Unit unit14 = Unit.f107790a;
            }
        }
        String strU = U(zVar);
        if (!(strU == null || strU.length() == 0)) {
            b0Var.i2(I(zVar), H(zVar));
            androidx.compose.ui.semantics.a aVar9 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar.C());
            b0Var.b(new b0.a(131072, aVar9 != null ? aVar9.b() : null));
            b0Var.a(256);
            b0Var.a(512);
            b0Var.N1(11);
            List list2 = (List) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var3.d());
            if ((list2 == null || list2.isEmpty()) && zVar.G().e(rVar.i()) && !r.o(zVar)) {
                b0Var.N1(b0Var.Q() | 20);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("androidx.compose.ui.semantics.id");
        CharSequence charSequenceA0 = b0Var.a0();
        if (!(charSequenceA0 == null || charSequenceA0.length() == 0) && zVar.G().e(rVar.i())) {
            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
        }
        if (zVar.G().e(f0Var3.M())) {
            arrayList.add("androidx.compose.ui.semantics.testTag");
        }
        if (zVar.G().e(f0Var3.K())) {
            arrayList.add("androidx.compose.ui.semantics.shapeType");
            arrayList.add("androidx.compose.ui.semantics.shapeRect");
            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
        }
        androidx.collection.j3<androidx.compose.ui.semantics.j0<?>> j3VarM = zVar.G().m();
        if (j3VarM != null) {
            Object[] objArr = j3VarM.f6033b;
            long[] jArr = j3VarM.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i16 = 0;
                while (true) {
                    long j10 = jArr[i16];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if (((j10 & 255) < 128 ? z10 : false) && (strA = ((androidx.compose.ui.semantics.j0) objArr[(i16 << 3) + i18]).a()) != null) {
                                arrayList.add(strA);
                                Unit unit15 = Unit.f107790a;
                            }
                            j10 >>= 8;
                            i18++;
                            z10 = true;
                        }
                        if (i17 != 8) {
                            break;
                        }
                        if (i16 == length) {
                            break;
                        }
                        i16++;
                        z10 = true;
                    }
                }
            }
            Unit unit16 = Unit.f107790a;
        }
        b0Var.c1(arrayList);
        androidx.compose.ui.semantics.s sVarG6 = zVar.G();
        androidx.compose.ui.semantics.f0 f0Var4 = androidx.compose.ui.semantics.f0.f35911a;
        androidx.compose.ui.semantics.m mVar = (androidx.compose.ui.semantics.m) androidx.compose.ui.semantics.t.a(sVarG6, f0Var4.G());
        if (mVar != null) {
            androidx.compose.ui.semantics.s sVarG7 = zVar.G();
            androidx.compose.ui.semantics.r rVar2 = androidx.compose.ui.semantics.r.f36017a;
            if (sVarG7.e(rVar2.B())) {
                b0Var.k1("android.widget.SeekBar");
            } else {
                b0Var.k1("android.widget.ProgressBar");
            }
            androidx.compose.ui.semantics.m.f35982d.getClass();
            if (mVar != androidx.compose.ui.semantics.m.f35984f) {
                b0Var.V1(b0.h.e(1, mVar.c().B().floatValue(), mVar.c().e().floatValue(), mVar.b()));
            }
            if (zVar.G().e(rVar2.B()) && r.n(zVar)) {
                float fB = mVar.b();
                float fFloatValue = mVar.c().e().floatValue();
                float fFloatValue2 = mVar.c().B().floatValue();
                if (fFloatValue < fFloatValue2) {
                    fFloatValue = fFloatValue2;
                }
                if (fB < fFloatValue) {
                    b0Var.b(b0.a.f43796r);
                }
                float fB2 = mVar.b();
                float fFloatValue3 = mVar.c().B().floatValue();
                float fFloatValue4 = mVar.c().e().floatValue();
                if (fFloatValue3 > fFloatValue4) {
                    fFloatValue3 = fFloatValue4;
                }
                if (fB2 > fFloatValue3) {
                    b0Var.b(b0.a.f43797s);
                }
            }
        }
        int i19 = Build.VERSION.SDK_INT;
        a.a(b0Var, zVar);
        androidx.compose.ui.platform.accessibility.a.d(zVar, b0Var);
        androidx.compose.ui.platform.accessibility.a.e(zVar, b0Var);
        androidx.compose.ui.semantics.p pVar = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var4.m());
        androidx.compose.ui.semantics.s sVarG8 = zVar.G();
        androidx.compose.ui.semantics.r rVar3 = androidx.compose.ui.semantics.r.f36017a;
        androidx.compose.ui.semantics.a aVar10 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVarG8, rVar3.y());
        if (pVar != null && aVar10 != null) {
            if (!androidx.compose.ui.platform.accessibility.a.b(zVar)) {
                b0Var.k1("android.widget.HorizontalScrollView");
            }
            if (pVar.a().invoke().floatValue() > 0.0f) {
                b0Var.Z1(true);
            }
            if (r.n(zVar)) {
                if (s0(pVar)) {
                    b0Var.b(b0.a.f43796r);
                    b0Var.b(!r.v(zVar) ? b0.a.G : b0.a.E);
                }
                if (r0(pVar)) {
                    b0Var.b(b0.a.f43797s);
                    b0Var.b(!r.v(zVar) ? b0.a.E : b0.a.G);
                }
            }
        }
        androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var4.U());
        if (pVar2 != null && aVar10 != null) {
            if (!androidx.compose.ui.platform.accessibility.a.b(zVar)) {
                b0Var.k1("android.widget.ScrollView");
            }
            if (pVar2.a().invoke().floatValue() > 0.0f) {
                b0Var.Z1(true);
            }
            if (r.n(zVar)) {
                if (s0(pVar2)) {
                    b0Var.b(b0.a.f43796r);
                    b0Var.b(b0.a.F);
                }
                if (r0(pVar2)) {
                    b0Var.b(b0.a.f43797s);
                    b0Var.b(b0.a.D);
                }
            }
        }
        if (i19 >= 29) {
            b.a(b0Var, zVar);
        }
        b0Var.Q1((CharSequence) androidx.compose.ui.semantics.t.a(zVar.G(), f0Var4.E()));
        if (r.n(zVar)) {
            androidx.compose.ui.semantics.a aVar11 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar3.g());
            if (aVar11 != null) {
                b0Var.b(new b0.a(262144, aVar11.b()));
                Unit unit17 = Unit.f107790a;
            }
            androidx.compose.ui.semantics.a aVar12 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar3.b());
            if (aVar12 != null) {
                b0Var.b(new b0.a(524288, aVar12.b()));
                Unit unit18 = Unit.f107790a;
            }
            androidx.compose.ui.semantics.a aVar13 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(zVar.G(), rVar3.f());
            if (aVar13 != null) {
                b0Var.b(new b0.a(1048576, aVar13.b()));
                Unit unit19 = Unit.f107790a;
            }
            if (zVar.G().e(rVar3.d())) {
                List list3 = (List) zVar.G().l(rVar3.d());
                int size2 = list3.size();
                androidx.collection.m0 m0Var = L2;
                if (size2 >= m0Var.f6066b) {
                    throw new IllegalStateException(android.support.v4.media.b.a(new StringBuilder("Can't have more than "), m0Var.f6066b, " custom actions for one widget"));
                }
                androidx.collection.q3 q3Var = new androidx.collection.q3(0, 1, null);
                androidx.collection.m2 m2VarD = androidx.collection.y2.d();
                if (this.f35606s.d(i10)) {
                    androidx.collection.m2 m2Var = (androidx.collection.m2) this.f35606s.g(i10);
                    androidx.collection.y1 y1Var = new androidx.collection.y1(0, 1, null);
                    int[] iArr = m0Var.f6065a;
                    int i20 = m0Var.f6066b;
                    for (int i21 = 0; i21 < i20; i21++) {
                        y1Var.b0(iArr[i21]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = list3.size();
                    for (int i22 = 0; i22 < size3; i22++) {
                        androidx.compose.ui.semantics.g gVar = (androidx.compose.ui.semantics.g) list3.get(i22);
                        Intrinsics.m(m2Var);
                        if (m2Var.e(gVar.b())) {
                            int iN = m2Var.n(gVar.b());
                            q3Var.n(iN, gVar.b());
                            m2VarD.l0(gVar.b(), iN);
                            y1Var.p0(iN);
                            b0Var.b(new b0.a(iN, gVar.b()));
                            Unit unit20 = Unit.f107790a;
                        } else {
                            arrayList2.add(gVar);
                        }
                    }
                    int size4 = arrayList2.size();
                    for (int i23 = 0; i23 < size4; i23++) {
                        androidx.compose.ui.semantics.g gVar2 = (androidx.compose.ui.semantics.g) arrayList2.get(i23);
                        int iW = y1Var.w(i23);
                        q3Var.n(iW, gVar2.b());
                        m2VarD.l0(gVar2.b(), iW);
                        b0Var.b(new b0.a(iW, gVar2.b()));
                    }
                } else {
                    int size5 = list3.size();
                    for (int i24 = 0; i24 < size5; i24++) {
                        androidx.compose.ui.semantics.g gVar3 = (androidx.compose.ui.semantics.g) list3.get(i24);
                        int iW2 = L2.w(i24);
                        q3Var.n(iW2, gVar3.b());
                        m2VarD.l0(gVar3.b(), iW2);
                        b0Var.b(new b0.a(iW2, gVar3.b()));
                    }
                }
                this.f35605r.n(i10, q3Var);
                this.f35606s.n(i10, m2VarD);
            }
        }
        b0Var.Y1(r.w(zVar, resources));
        int iR2 = this.B.r(i10, -1);
        if (iR2 != -1) {
            View viewD2 = t4.d(this.f35588a.J1(), iR2);
            if (viewD2 != null) {
                b0Var.n2(viewD2);
            } else {
                b0Var.o2(this.f35588a, iR2);
            }
            s(i10, b0Var, this.D, null);
        }
        int iR3 = this.C.r(i10, -1);
        if (iR3 != -1 && (viewD = t4.d(this.f35588a.J1(), iR3)) != null) {
            b0Var.l2(viewD);
            s(i10, b0Var, this.E, null);
        }
        CharSequence charSequence = (String) androidx.compose.ui.semantics.t.a(zVar.G(), androidx.compose.ui.semantics.g0.f35955a.a());
        if (charSequence != null) {
            b0Var.k1(charSequence);
            Unit unit21 = Unit.f107790a;
        }
    }

    private static final boolean r0(androidx.compose.ui.semantics.p pVar) {
        if (pVar.c().invoke().floatValue() <= 0.0f || pVar.b()) {
            return pVar.c().invoke().floatValue() < pVar.a().invoke().floatValue() && pVar.b();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(int i10, androidx.core.view.accessibility.b0 b0Var, String str, Bundle bundle) {
        androidx.compose.ui.semantics.z zVarB;
        float[] fArrB1;
        androidx.compose.ui.text.m4 m4VarC;
        androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) K().n(i10);
        if (b0Var2 == null || (zVarB = b0Var2.b()) == null) {
            return;
        }
        String strU = U(zVarB);
        if (Intrinsics.g(str, this.D)) {
            int iR = this.B.r(i10, -1);
            if (iR != -1) {
                b0Var.H().putInt(str, iR);
                return;
            }
            return;
        }
        if (Intrinsics.g(str, this.E)) {
            int iR2 = this.C.r(i10, -1);
            if (iR2 != -1) {
                b0Var.H().putInt(str, iR2);
                return;
            }
            return;
        }
        int i11 = 0;
        if (zVarB.G().e(androidx.compose.ui.semantics.r.f36017a.i()) && bundle != null && Intrinsics.g(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i13 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i13 <= 0 || i12 < 0) {
                return;
            }
            if (i12 < (strU != null ? strU.length() : Integer.MAX_VALUE) && (m4VarC = t4.c(zVarB.G())) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    int i15 = i12 + i14;
                    if (i15 >= m4VarC.l().n().length()) {
                        arrayList.add(null);
                    } else {
                        arrayList.add(d1(zVarB, m4VarC.d(i15)));
                    }
                }
                b0Var.H().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
            return;
        }
        androidx.compose.ui.semantics.s sVarG = zVarB.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        if (sVarG.e(f0Var.M()) && bundle != null && Intrinsics.g(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.M());
            if (str2 != null) {
                b0Var.H().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (Intrinsics.g(str, "androidx.compose.ui.semantics.id")) {
            b0Var.H().putInt(str, zVarB.s());
            return;
        }
        if (Intrinsics.g(str, "androidx.compose.ui.semantics.shapeType")) {
            androidx.compose.ui.graphics.j5 j5Var = (androidx.compose.ui.graphics.j5) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.K());
            if (j5Var != null) {
                o0.j jVarA0 = a0(zVarB, J(b0Var), j5Var);
                androidx.compose.ui.graphics.y3 y3VarC = C(j5Var, jVarA0.z(), ((androidx.compose.ui.node.l0) zVarB.t()).getLayoutDirection());
                if (y3VarC instanceof y3.b) {
                    b0Var.H().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    b0Var.H().putParcelable("androidx.compose.ui.semantics.shapeRect", W0(y3VarC, jVarA0.t(), jVarA0.B()));
                    return;
                } else if (y3VarC instanceof y3.c) {
                    b0Var.H().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    b0Var.H().putParcelable("androidx.compose.ui.semantics.shapeRect", W0(y3VarC, jVarA0.t(), jVarA0.B()));
                    b0Var.H().putFloatArray("androidx.compose.ui.semantics.shapeCorners", b1(y3VarC));
                    return;
                } else {
                    if (!(y3VarC instanceof y3.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    b0Var.H().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    b0Var.H().putParcelable("androidx.compose.ui.semantics.shapeRegion", c1(y3VarC, jVarA0.t(), jVarA0.B()));
                    return;
                }
            }
            return;
        }
        if (Intrinsics.g(str, "androidx.compose.ui.semantics.shapeRect")) {
            androidx.compose.ui.graphics.j5 j5Var2 = (androidx.compose.ui.graphics.j5) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.K());
            if (j5Var2 != null) {
                o0.j jVarA02 = a0(zVarB, J(b0Var), j5Var2);
                Rect rectW0 = W0(C(j5Var2, jVarA02.z(), ((androidx.compose.ui.node.l0) zVarB.t()).getLayoutDirection()), jVarA02.t(), jVarA02.B());
                if (rectW0 != null) {
                    b0Var.H().putParcelable("androidx.compose.ui.semantics.shapeRect", rectW0);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.g(str, "androidx.compose.ui.semantics.shapeCorners")) {
            androidx.compose.ui.graphics.j5 j5Var3 = (androidx.compose.ui.graphics.j5) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.K());
            if (j5Var3 == null || (fArrB1 = b1(C(j5Var3, a0(zVarB, J(b0Var), j5Var3).z(), ((androidx.compose.ui.node.l0) zVarB.t()).getLayoutDirection()))) == null) {
                return;
            }
            b0Var.H().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrB1);
            return;
        }
        if (Intrinsics.g(str, "androidx.compose.ui.semantics.shapeRegion")) {
            androidx.compose.ui.graphics.j5 j5Var4 = (androidx.compose.ui.graphics.j5) androidx.compose.ui.semantics.t.a(zVarB.G(), f0Var.K());
            if (j5Var4 != null) {
                o0.j jVarA03 = a0(zVarB, J(b0Var), j5Var4);
                Region regionC1 = c1(C(j5Var4, jVarA03.z(), ((androidx.compose.ui.node.l0) zVarB.t()).getLayoutDirection()), jVarA03.t(), jVarA03.B());
                if (regionC1 != null) {
                    b0Var.H().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionC1);
                    return;
                }
                return;
            }
            return;
        }
        androidx.collection.j3<androidx.compose.ui.semantics.j0<?>> j3VarM = zVarB.G().m();
        if (j3VarM == null) {
            return;
        }
        Object[] objArr = j3VarM.f6033b;
        long[] jArr = j3VarM.f6032a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j10 = jArr[i16];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i17 = 8 - ((~(i16 - length)) >>> 31);
                for (int i18 = i11; i18 < i17; i18++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.j0 j0Var = (androidx.compose.ui.semantics.j0) objArr[(i16 << 3) + i18];
                        String strA = j0Var.a();
                        if (Intrinsics.g(strA, str)) {
                            Object objA = androidx.compose.ui.semantics.t.a(zVarB.G(), j0Var);
                            if (objA instanceof Serializable) {
                                b0Var.H().putSerializable(strA, (Serializable) objA);
                            } else {
                                if (!(objA instanceof Parcelable)) {
                                    throw new IllegalStateException("Accessibility extra values must be either Serializable or Parcelable.");
                                }
                                b0Var.H().putParcelable(strA, (Parcelable) objA);
                            }
                        } else {
                            continue;
                        }
                    }
                    j10 >>= 8;
                }
                if (i17 != 8) {
                    return;
                }
            }
            if (i16 == length) {
                return;
            }
            i16++;
            i11 = 0;
        }
    }

    private static final boolean s0(androidx.compose.ui.semantics.p pVar) {
        if (pVar.c().invoke().floatValue() >= pVar.a().invoke().floatValue() || pVar.b()) {
            return pVar.c().invoke().floatValue() > 0.0f && pVar.b();
        }
        return true;
    }

    private final long t(androidx.compose.ui.semantics.z zVar, androidx.compose.ui.semantics.z zVar2, long j10) {
        o0.g.f114490b.getClass();
        if (o0.g.l(j10, o0.g.f114491c)) {
            return j10;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        androidx.compose.ui.semantics.s sVarG = zVar2.G();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        androidx.compose.ui.semantics.p pVar = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(sVarG, f0Var.m());
        if (pVar != null && pVar.b()) {
            fIntBitsToFloat = -fIntBitsToFloat;
        }
        if (r.v(zVar)) {
            fIntBitsToFloat = -fIntBitsToFloat;
        }
        androidx.compose.ui.semantics.p pVar2 = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(zVar2.G(), f0Var.U());
        if (pVar2 != null && pVar2.b()) {
            fIntBitsToFloat2 = -fIntBitsToFloat2;
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    private final boolean t0(int i10, List<r4> list) {
        boolean z10;
        r4 r4VarA = t4.a(list, i10);
        if (r4VarA != null) {
            z10 = false;
        } else {
            r4 r4Var = new r4(i10, this.Q, null, null, null, null);
            z10 = true;
            r4VarA = r4Var;
        }
        this.Q.add(r4VarA);
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect u(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.unit.t tVarA = b0Var.a();
        return Z0(tVarA.t(), tVarA.B(), tVarA.x(), tVarA.j());
    }

    private final boolean u0(int i10) {
        if (!i0() || e0(i10)) {
            return false;
        }
        int i11 = this.f35598k;
        if (i11 != Integer.MIN_VALUE) {
            F0(this, i11, 65536, null, null, 12, null);
        }
        this.f35598k = i10;
        this.f35588a.invalidate();
        F0(this, i10, 32768, null, null, 12, null);
        return true;
    }

    private final void v0() {
        this.f35594g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0(r4 r4Var) {
        if (r4Var.E3()) {
            androidx.compose.ui.node.b2 b2VarB = this.f35588a.B();
            androidx.compose.ui.node.b2.a(b2VarB).m(r4Var, this.X, new j(r4Var, this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean x(androidx.collection.q0<androidx.compose.ui.semantics.b0> q0Var, boolean z10, int i10, long j10) {
        androidx.compose.ui.semantics.j0<androidx.compose.ui.semantics.p> j0VarM;
        androidx.compose.ui.semantics.p pVar;
        o0.g.f114490b.getClass();
        if (o0.g.l(j10, o0.g.f114493e) || (((9223372034707292159L & j10) + o0.d.f114484i) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z10) {
            j0VarM = androidx.compose.ui.semantics.f0.f35911a.U();
        } else {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            j0VarM = androidx.compose.ui.semantics.f0.f35911a.m();
        }
        Object[] objArr = q0Var.f6157c;
        long[] jArr = q0Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((j11 & 255) < 128) {
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) objArr[(i11 << 3) + i13];
                        if (androidx.compose.ui.unit.u.f(b0Var.a()).f(j10) && (pVar = (androidx.compose.ui.semantics.p) androidx.compose.ui.semantics.t.a(b0Var.b().G(), j0VarM)) != null) {
                            int i14 = pVar.b() ? -i10 : i10;
                            if (i10 == 0 && pVar.b()) {
                                i14 = -1;
                            }
                            if (i14 < 0) {
                                if (pVar.c().invoke().floatValue() > 0.0f) {
                                    z11 = true;
                                }
                            } else if (pVar.c().invoke().floatValue() < pVar.a().invoke().floatValue()) {
                            }
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return z11;
                }
            }
            if (i11 == length) {
                return z11;
            }
            i11++;
        }
    }

    private final long x0(androidx.compose.ui.semantics.z zVar, androidx.compose.ui.semantics.z zVar2, long j10) {
        long jH;
        o0.j jVarA = androidx.compose.ui.layout.k0.a(((androidx.compose.ui.node.l0) zVar2.t()).X());
        androidx.compose.ui.layout.j0 j0VarH0 = ((androidx.compose.ui.node.m1) ((androidx.compose.ui.node.l0) zVar2.t()).X()).h0();
        if (j0VarH0 != null) {
            jH = androidx.compose.ui.layout.k0.h(j0VarH0);
        } else {
            o0.g.f114490b.getClass();
            jH = o0.g.f114491c;
        }
        o0.j jVarT = jVarA.T(jH);
        o0.j jVarC = o0.k.c(o0.g.w(zVar.y(), j10), androidx.compose.ui.unit.w.h(zVar.D()));
        float fY0 = y0(jVarC.t() - jVarT.t(), jVarC.x() - jVarT.x());
        float fY02 = y0(jVarC.B() - jVarT.B(), jVarC.j() - jVarT.j());
        return (((long) Float.floatToRawIntBits(fY0)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fY02)));
    }

    private final void y() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (g0()) {
                C0(this.f35588a.b().e(), this.H);
            }
            Unit unit = Unit.f107790a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                I0(K());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    i1();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static final float y0(float f10, float f11) {
        if (Math.signum(f10) == Math.signum(f11)) {
            return Math.abs(f10) < Math.abs(f11) ? f10 : f11;
        }
        return 0.0f;
    }

    private final boolean z(int i10) {
        if (!e0(i10)) {
            return false;
        }
        this.f35598k = Integer.MIN_VALUE;
        this.f35600m = null;
        this.f35588a.invalidate();
        F0(this, i10, 65536, null, null, 12, null);
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x001a -> B:8:0x001b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:8:0x001b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private final boolean z0(androidx.compose.ui.semantics.z r15) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.q.z0(androidx.compose.ui.semantics.z):boolean");
    }

    public final boolean E(@qd.l MotionEvent motionEvent) {
        if (!i0()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iD0 = d0(motionEvent.getX(), motionEvent.getY());
            boolean zDispatchGenericMotionEvent = this.f35588a.J1().dispatchGenericMotionEvent(motionEvent);
            h1(iD0);
            if (iD0 == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.f35589b == Integer.MIN_VALUE) {
            return this.f35588a.J1().dispatchGenericMotionEvent(motionEvent);
        }
        h1(Integer.MIN_VALUE);
        return true;
    }

    public final boolean G() {
        return this.f35592e;
    }

    public final void L0(boolean z10) {
        this.f35592e = z10;
        this.f35611x = true;
    }

    @qd.l
    public final String M() {
        return this.E;
    }

    @qd.l
    public final String N() {
        return this.D;
    }

    public final void O0(int i10) {
        this.f35589b = i10;
    }

    public final void P0(@qd.l androidx.collection.x1 x1Var) {
        this.C = x1Var;
    }

    public final int Q() {
        return this.f35589b;
    }

    public final void Q0(@qd.l androidx.collection.x1 x1Var) {
        this.B = x1Var;
    }

    @qd.l
    public final androidx.collection.x1 S() {
        return this.C;
    }

    public final void S0(@qd.l Function1<? super AccessibilityEvent, Boolean> function1) {
        this.f35590c = function1;
    }

    @qd.l
    public final androidx.collection.x1 T() {
        return this.B;
    }

    public final void T0(@qd.m Boolean bool) {
        this.f35595h = bool;
    }

    public final void U0(long j10) {
        this.f35593f = j10;
    }

    @qd.l
    public final Function1<AccessibilityEvent, Boolean> W() {
        return this.f35590c;
    }

    @qd.m
    public final Boolean Y() {
        return this.f35595h;
    }

    public final long Z() {
        return this.f35593f;
    }

    @qd.l
    public final AndroidComposeView c0() {
        return this.f35588a;
    }

    @androidx.annotation.m1
    public final int d0(float f10, float f11) {
        int iB0;
        androidx.compose.ui.node.z1.j(this.f35588a, false, 1, null);
        androidx.compose.ui.node.w wVar = new androidx.compose.ui.node.w();
        androidx.compose.ui.node.l0.X0(this.f35588a.getRoot(), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), wVar, 0, false, 12, null);
        int iL = CollectionsKt.L(wVar);
        while (true) {
            iB0 = Integer.MIN_VALUE;
            if (-1 >= iL) {
                break;
            }
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(wVar.get(iL));
            if (this.f35588a.J1().c().get(l0VarZ) != null) {
                return Integer.MIN_VALUE;
            }
            if (l0VarZ.D0().s(8)) {
                iB0 = B0(l0VarZ.Z());
                androidx.compose.ui.semantics.z zVarA = androidx.compose.ui.semantics.a0.a(l0VarZ, false);
                if (androidx.compose.ui.semantics.e0.o(zVarA) && !androidx.compose.ui.semantics.c0.a(zVarA)) {
                    break;
                }
            }
            iL--;
        }
        return iB0;
    }

    public final boolean g0() {
        if (this.f35592e) {
            return true;
        }
        return this.f35591d.isEnabled() && !L().isEmpty();
    }

    @Override // androidx.core.view.a
    @qd.l
    public androidx.core.view.accessibility.g0 getAccessibilityNodeProvider(@qd.l View view) {
        return this.f35597j;
    }

    public final void m0(@qd.l androidx.compose.ui.node.l0 l0Var) {
        this.f35611x = true;
        if (g0()) {
            l0(l0Var);
        }
    }

    public final void n0() {
        this.f35611x = true;
        Handler handlerO = O();
        if (!g0() || this.I || handlerO == null) {
            return;
        }
        this.I = true;
        handlerO.post(this.M);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z10) {
        this.f35594g = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean z10) {
        this.f35594g = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@qd.l View view) {
        if (this.f35591d.isEnabled()) {
            this.f35594g = null;
        }
        this.f35591d.addAccessibilityStateChangeListener(this);
        this.f35591d.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@qd.l View view) {
        Handler handlerO = O();
        Intrinsics.m(handlerO);
        handlerO.removeCallbacks(this.M);
        this.f35591d.removeAccessibilityStateChangeListener(this);
        this.f35591d.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c4, code lost:
    
        if (kotlinx.coroutines.c1.b(r7, r0) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006a, B:30:0x0072, B:32:0x007b, B:34:0x0084, B:35:0x0095, B:38:0x00a2, B:39:0x00a9, B:20:0x0047, B:23:0x004e), top: B:46:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00c4 -> B:14:0x0032). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(@qd.l Continuation<? super Unit> continuation) {
        f fVar;
        androidx.collection.b2 b2Var;
        kotlinx.coroutines.channels.r<Unit> it;
        androidx.collection.b2 b2Var2;
        Object objC;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f35627e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f35627e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj = fVar.f35625c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f35627e;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                b2Var = new androidx.collection.b2(0, 1, null);
                it = this.f35610w.iterator();
                fVar.f35623a = b2Var;
                fVar.f35624b = it;
                fVar.f35627e = 1;
                objC = it.c(fVar);
                if (objC != coroutineSingletons) {
                }
            } else if (i11 == 1) {
                it = (kotlinx.coroutines.channels.r) fVar.f35624b;
                b2Var2 = (androidx.collection.b2) fVar.f35623a;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) fVar.f35624b;
                b2Var2 = (androidx.collection.b2) fVar.f35623a;
                ResultKt.n(obj);
                b2Var = b2Var2;
                fVar.f35623a = b2Var;
                fVar.f35624b = it;
                fVar.f35627e = 1;
                objC = it.c(fVar);
                if (objC != coroutineSingletons) {
                    return coroutineSingletons;
                }
                b2Var2 = b2Var;
                obj = objC;
                if (((Boolean) obj).booleanValue()) {
                    this.f35609v.clear();
                    return Unit.f107790a;
                }
                it.next();
                if (g0()) {
                    int size = this.f35609v.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) this.f35609v.t(i12);
                        J0(l0Var, b2Var2);
                        K0(l0Var);
                    }
                    b2Var2.K();
                    Handler handlerO = O();
                    if (!this.I && handlerO != null) {
                        this.I = true;
                        handlerO.post(this.M);
                    }
                }
                this.f35609v.clear();
                this.f35603p.P();
                this.f35604q.P();
                long j10 = this.f35593f;
                fVar.f35623a = b2Var2;
                fVar.f35624b = it;
                fVar.f35627e = 2;
            }
        } catch (Throwable th) {
            this.f35609v.clear();
            throw th;
        }
    }

    public final boolean w(boolean z10, int i10, long j10) {
        if (Intrinsics.g(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return x(K(), z10, i10, j10);
        }
        return false;
    }
}