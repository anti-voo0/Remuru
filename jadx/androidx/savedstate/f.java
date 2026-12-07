package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: SavedStateReader.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010$\n\u0002\b\t\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0001\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u0004\u0018\u00010*2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.J-\u00102\u001a\u00028\u0000\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b2\u00103J$\u00104\u001a\u00028\u0000\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b4\u00105J/\u00106\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b6\u00103J&\u00107\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b7\u00105J-\u0010:\u001a\u00028\u0000\"\b\b\u0000\u0010-*\u0002082\u0006\u0010\b\u001a\u00020\u00072\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b:\u0010;J$\u0010<\u001a\u00028\u0000\"\n\b\u0000\u0010-\u0018\u0001*\u0002082\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b<\u0010=J/\u0010>\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010-*\u0002082\u0006\u0010\b\u001a\u00020\u00072\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b>\u0010;J&\u0010?\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010-\u0018\u0001*\u0002082\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b?\u0010=J\u0015\u0010A\u001a\u00020@2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u0004\u0018\u00010@2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bC\u0010BJ\u0015\u0010E\u001a\u00020D2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u0004\u0018\u00010D2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bG\u0010FJ\u001f\u0010I\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030H2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u000e\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0018\u00010H2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bK\u0010JJ\u0015\u0010L\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bN\u0010MJ\u001b\u0010P\u001a\b\u0012\u0004\u0012\u00020%0O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bR\u0010QJ\u001b\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00170O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bS\u0010QJ\u001d\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bT\u0010QJ\u001f\u0010U\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bU\u0010QJ!\u0010V\u001a\u000e\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0018\u00010O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bV\u0010QJ\u001b\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bW\u0010QJ\u001d\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010O2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bX\u0010QJ3\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000O\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\bY\u0010ZJ*\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000O\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b[\u0010QJ5\u0010\\\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010O\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b\\\u0010ZJ,\u0010]\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010O\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b]\u0010QJ\u0015\u0010_\u001a\u00020^2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u0004\u0018\u00010^2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\ba\u0010`J\u0015\u0010c\u001a\u00020b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u0004\u0018\u00010b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\be\u0010dJ\u001b\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00170H2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010H2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bh\u0010gJ\u0015\u0010j\u001a\u00020i2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u0004\u0018\u00010i2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bl\u0010kJ\u0015\u0010n\u001a\u00020m2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u0004\u0018\u00010m2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bp\u0010oJ\u0015\u0010r\u001a\u00020q2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u0004\u0018\u00010q2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bt\u0010sJ\u0015\u0010v\u001a\u00020u2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u0004\u0018\u00010u2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bx\u0010wJ\u001b\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00070H2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\by\u0010zJ\u001d\u0010{\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010H2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b{\u0010zJ3\u0010|\u001a\b\u0012\u0004\u0012\u00028\u00000H\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b|\u0010}J*\u0010~\u001a\b\u0012\u0004\u0012\u00028\u00000H\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b~\u0010\u007fJ7\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010H\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0005\b\u0080\u0001\u0010}J.\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010H\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0005\b\u0081\u0001\u0010\u007fJ7\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J.\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J9\u0010\u0087\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0082\u0001\"\b\b\u0000\u0010-*\u00020/2\u0006\u0010\b\u001a\u00020\u00072\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0006\b\u0087\u0001\u0010\u0084\u0001J0\u0010\u0088\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0082\u0001\"\n\b\u0000\u0010-\u0018\u0001*\u00020/2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0006\b\u0088\u0001\u0010\u0086\u0001J\u001c\u0010\u0089\u0001\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J \u0010\u008b\u0001\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008a\u0001J\u0010\u0010\u008c\u0001\u001a\u00020%¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0010\u0010\u008e\u0001\u001a\u00020\r¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0017\u0010\u0090\u0001\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0005\b\u0090\u0001\u0010\u000fJ\u001a\u0010\u0091\u0001\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0005\b\u0091\u0001\u0010\u000fJ\u001d\u0010\u0093\u0001\u001a\u00020\r2\u000b\u0010\u0092\u0001\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0010\u0010\u0095\u0001\u001a\u00020%¢\u0006\u0006\b\u0095\u0001\u0010\u008d\u0001J\u0010\u0010\u0096\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001f\u0010\u0099\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0098\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0013\u0010\u009b\u0001\u001a\u00020\u0007HÖ\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u0097\u0001J\u0013\u0010\u009c\u0001\u001a\u00020%HÖ\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u008d\u0001J\u001e\u0010\u009d\u0001\u001a\u00020\r2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006¡\u0001"}, d2 = {"Landroidx/savedstate/f;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "source", "b", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "", "key", "Landroid/os/IBinder;", "i", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/IBinder;", "j", "", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Z", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "", "o", "(Landroid/os/Bundle;Ljava/lang/String;)C", "r", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Character;", "", "s", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/CharSequence;", "x", "", "y", "(Landroid/os/Bundle;Ljava/lang/String;)D", "B", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Double;", "", "C", "(Landroid/os/Bundle;Ljava/lang/String;)F", "F", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Float;", "", "G", "(Landroid/os/Bundle;Ljava/lang/String;)I", "L", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "", "Q", "(Landroid/os/Bundle;Ljava/lang/String;)J", "T", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "Landroid/os/Parcelable;", "Lkotlin/reflect/KClass;", "parcelableClass", "V", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Landroid/os/Parcelable;", "U", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "f0", "e0", "Ljava/io/Serializable;", "serializableClass", "N", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/io/Serializable;", "M", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "P", "O", "Landroid/util/Size;", "m0", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/util/Size;", "p0", "Landroid/util/SizeF;", "n0", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/util/SizeF;", "o0", "", "h0", "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle;", "i0", "u0", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "z0", "", "J", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "K", "v", "w", "j0", "k0", "x0", "y0", "b0", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/util/List;", "a0", "d0", "c0", "", "l", "(Landroid/os/Bundle;Ljava/lang/String;)[Z", "m", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;)[C", "q", "t", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/CharSequence;", "u", "", "z", "(Landroid/os/Bundle;Ljava/lang/String;)[D", "A", "", "D", "(Landroid/os/Bundle;Ljava/lang/String;)[F", "E", "", "H", "(Landroid/os/Bundle;Ljava/lang/String;)[I", "I", "", "R", "(Landroid/os/Bundle;Ljava/lang/String;)[J", "S", "v0", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "w0", "X", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)[Landroid/os/Parcelable;", "W", "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Parcelable;", "Z", "Y", "Landroid/util/SparseArray;", "r0", "(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Landroid/util/SparseArray;", "q0", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/util/SparseArray;", "t0", "s0", "g0", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;", "l0", "D0", "(Landroid/os/Bundle;)I", "B0", "(Landroid/os/Bundle;)Z", "C0", "c", "other", "d", "(Landroid/os/Bundle;Landroid/os/Bundle;)Z", "e", "f", "(Landroid/os/Bundle;)Ljava/lang/String;", "", "E0", "(Landroid/os/Bundle;)Ljava/util/Map;", "F0", "A0", "g", "(Landroid/os/Bundle;Ljava/lang/Object;)Z", "a", "Landroid/os/Bundle;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSavedStateReader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,915:1\n653#1:916\n689#1:917\n510#1:918\n545#1:919\n1#2:920\n*S KotlinDebug\n*F\n+ 1 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n421#1:916\n426#1:917\n456#1:918\n461#1:919\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Bundle f63044a;

    @PublishedApi
    private /* synthetic */ f(Bundle bundle) {
        this.f63044a = bundle;
    }

    @qd.m
    public static final double[] A(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getDoubleArray(key);
    }

    public static int A0(Bundle bundle) {
        return bundle.hashCode();
    }

    @qd.m
    public static final Double B(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        double d10 = bundle.getDouble(key, Double.MIN_VALUE);
        if (d10 == Double.MIN_VALUE && bundle.getDouble(key, Double.MAX_VALUE) == Double.MAX_VALUE) {
            return null;
        }
        return Double.valueOf(d10);
    }

    public static final boolean B0(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final float C(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        float f10 = bundle.getFloat(key, Float.MIN_VALUE);
        if (f10 != Float.MIN_VALUE || bundle.getFloat(key, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f10;
        }
        h.a(key);
        throw null;
    }

    public static final boolean C0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.containsKey(key) && bundle.get(key) == null;
    }

    @qd.l
    public static final float[] D(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        float[] floatArray = bundle.getFloatArray(key);
        if (floatArray != null) {
            return floatArray;
        }
        h.a(key);
        throw null;
    }

    public static final int D0(Bundle bundle) {
        return bundle.size();
    }

    @qd.m
    public static final float[] E(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getFloatArray(key);
    }

    @qd.l
    public static final Map<String, Object> E0(Bundle bundle) {
        MapBuilder mapBuilder = new MapBuilder(bundle.size());
        for (String str : bundle.keySet()) {
            Intrinsics.m(str);
            mapBuilder.put(str, bundle.get(str));
        }
        return MapsKt.d(mapBuilder);
    }

    @qd.m
    public static final Float F(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        float f10 = bundle.getFloat(key, Float.MIN_VALUE);
        if (f10 == Float.MIN_VALUE && bundle.getFloat(key, Float.MAX_VALUE) == Float.MAX_VALUE) {
            return null;
        }
        return Float.valueOf(f10);
    }

    public static String F0(Bundle bundle) {
        return "SavedStateReader(source=" + bundle + ')';
    }

    public static final int G(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 != Integer.MIN_VALUE || bundle.getInt(key, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i10;
        }
        h.a(key);
        throw null;
    }

    @qd.l
    public static final int[] H(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        int[] intArray = bundle.getIntArray(key);
        if (intArray != null) {
            return intArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final int[] I(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getIntArray(key);
    }

    @qd.l
    public static final List<Integer> J(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(key);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final List<Integer> K(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getIntegerArrayList(key);
    }

    @qd.m
    public static final Integer L(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        int i10 = bundle.getInt(key, Integer.MIN_VALUE);
        if (i10 == Integer.MIN_VALUE && bundle.getInt(key, Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(i10);
    }

    public static final <T extends Serializable> T M(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T extends Serializable> T N(Bundle bundle, @qd.l String key, @qd.l KClass<T> serializableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(serializableClass, "serializableClass");
        T t10 = (T) androidx.core.os.d.e(bundle, key, JvmClassMappingKt.e(serializableClass));
        if (t10 != null) {
            return t10;
        }
        h.a(key);
        throw null;
    }

    public static final <T extends Serializable> T O(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.m
    public static final <T extends Serializable> T P(Bundle bundle, @qd.l String key, @qd.l KClass<T> serializableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(serializableClass, "serializableClass");
        return (T) androidx.core.os.d.e(bundle, key, JvmClassMappingKt.e(serializableClass));
    }

    public static final long Q(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 != Long.MIN_VALUE || bundle.getLong(key, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j10;
        }
        h.a(key);
        throw null;
    }

    @qd.l
    public static final long[] R(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        long[] longArray = bundle.getLongArray(key);
        if (longArray != null) {
            return longArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final long[] S(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getLongArray(key);
    }

    @qd.m
    public static final Long T(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        long j10 = bundle.getLong(key, Long.MIN_VALUE);
        if (j10 == Long.MIN_VALUE && bundle.getLong(key, Long.MAX_VALUE) == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(j10);
    }

    public static final <T extends Parcelable> T U(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T extends Parcelable> T V(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        T t10 = (T) androidx.core.os.d.b(bundle, key, JvmClassMappingKt.e(parcelableClass));
        if (t10 != null) {
            return t10;
        }
        h.a(key);
        throw null;
    }

    public static final <T extends Parcelable> T[] W(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T extends Parcelable> T[] X(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        T[] tArr = (T[]) Z(bundle, key, parcelableClass);
        if (tArr != null) {
            return tArr;
        }
        h.a(key);
        throw null;
    }

    public static final <T extends Parcelable> T[] Y(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.m
    public static final <T extends Parcelable> T[] Z(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        T[] tArr = (T[]) androidx.core.os.d.c(bundle, key, JvmClassMappingKt.e(parcelableClass));
        if (tArr != null) {
            return tArr;
        }
        return null;
    }

    public static final /* synthetic */ f a(Bundle bundle) {
        return new f(bundle);
    }

    public static final <T extends Parcelable> List<T> a0(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @PublishedApi
    public static Bundle b(@qd.l Bundle source) {
        Intrinsics.p(source, "source");
        return source;
    }

    @qd.l
    public static final <T extends Parcelable> List<T> b0(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        ArrayList arrayListD = androidx.core.os.d.d(bundle, key, JvmClassMappingKt.e(parcelableClass));
        if (arrayListD != null) {
            return arrayListD;
        }
        h.a(key);
        throw null;
    }

    public static final boolean c(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.containsKey(key);
    }

    public static final <T extends Parcelable> List<T> c0(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    public static final boolean d(Bundle bundle, @qd.l Bundle other) {
        Intrinsics.p(other, "other");
        return i.d(bundle, other);
    }

    @qd.m
    public static final <T extends Parcelable> List<T> d0(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        return androidx.core.os.d.d(bundle, key, JvmClassMappingKt.e(parcelableClass));
    }

    public static final int e(Bundle bundle) {
        return i.e(bundle);
    }

    public static final <T extends Parcelable> T e0(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final String f(Bundle bundle) {
        int size = bundle.size();
        if (size > 429496729) {
            size = 429496729;
        }
        StringBuilder sb2 = new StringBuilder((size * 5) + 2);
        i.f(bundle, sb2, new ArrayList());
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @qd.m
    public static final <T extends Parcelable> T f0(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        return (T) androidx.core.os.d.b(bundle, key, JvmClassMappingKt.e(parcelableClass));
    }

    public static boolean g(Bundle bundle, Object obj) {
        return (obj instanceof f) && Intrinsics.g(bundle, ((f) obj).f63044a);
    }

    @qd.l
    public static final Bundle g0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 != null) {
            return bundle2;
        }
        h.a(key);
        throw null;
    }

    public static final boolean h(Bundle bundle, Bundle bundle2) {
        return Intrinsics.g(bundle, bundle2);
    }

    @qd.l
    public static final Bundle[] h0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return (Bundle[]) X(bundle, key, Reflection.d(Bundle.class));
    }

    @qd.l
    public static final IBinder i(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        IBinder binder = bundle.getBinder(key);
        if (binder != null) {
            return binder;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final Bundle[] i0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return (Bundle[]) Z(bundle, key, Reflection.d(Bundle.class));
    }

    @qd.m
    public static final IBinder j(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getBinder(key);
    }

    @qd.l
    public static final List<Bundle> j0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return b0(bundle, key, Reflection.d(Bundle.class));
    }

    public static final boolean k(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return z10;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final List<Bundle> k0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return d0(bundle, key, Reflection.d(Bundle.class));
    }

    @qd.l
    public static final boolean[] l(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        boolean[] booleanArray = bundle.getBooleanArray(key);
        if (booleanArray != null) {
            return booleanArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final Bundle l0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getBundle(key);
    }

    @qd.m
    public static final boolean[] m(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getBooleanArray(key);
    }

    @qd.l
    public static final Size m0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        Size size = bundle.getSize(key);
        if (size != null) {
            return size;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final Boolean n(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        boolean z10 = bundle.getBoolean(key, false);
        if (z10 || !bundle.getBoolean(key, true)) {
            return Boolean.valueOf(z10);
        }
        return null;
    }

    @qd.l
    public static final SizeF n0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        SizeF sizeF = bundle.getSizeF(key);
        if (sizeF != null) {
            return sizeF;
        }
        h.a(key);
        throw null;
    }

    public static final char o(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        char c10 = bundle.getChar(key, (char) 0);
        if (c10 != 0 || bundle.getChar(key, CharCompanionObject.f108275c) != 65535) {
            return c10;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final SizeF o0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getSizeF(key);
    }

    @qd.l
    public static final char[] p(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        char[] charArray = bundle.getCharArray(key);
        if (charArray != null) {
            return charArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final Size p0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getSize(key);
    }

    @qd.m
    public static final char[] q(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getCharArray(key);
    }

    public static final <T extends Parcelable> SparseArray<T> q0(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.m
    public static final Character r(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        char c10 = bundle.getChar(key, (char) 0);
        if (c10 == 0 && bundle.getChar(key, CharCompanionObject.f108275c) == 65535) {
            return null;
        }
        return Character.valueOf(c10);
    }

    @qd.l
    public static final <T extends Parcelable> SparseArray<T> r0(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        SparseArray<T> sparseArrayT0 = t0(bundle, key, parcelableClass);
        if (sparseArrayT0 != null) {
            return sparseArrayT0;
        }
        h.a(key);
        throw null;
    }

    @qd.l
    public static final CharSequence s(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        CharSequence charSequence = bundle.getCharSequence(key);
        if (charSequence != null) {
            return charSequence;
        }
        h.a(key);
        throw null;
    }

    public static final <T extends Parcelable> SparseArray<T> s0(Bundle bundle, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final CharSequence[] t(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        CharSequence[] charSequenceArray = bundle.getCharSequenceArray(key);
        if (charSequenceArray != null) {
            return charSequenceArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final <T extends Parcelable> SparseArray<T> t0(Bundle bundle, @qd.l String key, @qd.l KClass<T> parcelableClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(parcelableClass, "parcelableClass");
        return androidx.core.os.d.f(bundle, key, JvmClassMappingKt.e(parcelableClass));
    }

    @qd.m
    public static final CharSequence[] u(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getCharSequenceArray(key);
    }

    @qd.l
    public static final String u0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        String string = bundle.getString(key);
        if (string != null) {
            return string;
        }
        h.a(key);
        throw null;
    }

    @qd.l
    public static final List<CharSequence> v(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        ArrayList<CharSequence> charSequenceArrayList = bundle.getCharSequenceArrayList(key);
        if (charSequenceArrayList != null) {
            return charSequenceArrayList;
        }
        h.a(key);
        throw null;
    }

    @qd.l
    public static final String[] v0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        String[] stringArray = bundle.getStringArray(key);
        if (stringArray != null) {
            return stringArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final List<CharSequence> w(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getCharSequenceArrayList(key);
    }

    @qd.m
    public static final String[] w0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getStringArray(key);
    }

    @qd.m
    public static final CharSequence x(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getCharSequence(key);
    }

    @qd.l
    public static final List<String> x0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(key);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        h.a(key);
        throw null;
    }

    public static final double y(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        double d10 = bundle.getDouble(key, Double.MIN_VALUE);
        if (d10 != Double.MIN_VALUE || bundle.getDouble(key, Double.MAX_VALUE) != Double.MAX_VALUE) {
            return d10;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final List<String> y0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getStringArrayList(key);
    }

    @qd.l
    public static final double[] z(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        double[] doubleArray = bundle.getDoubleArray(key);
        if (doubleArray != null) {
            return doubleArray;
        }
        h.a(key);
        throw null;
    }

    @qd.m
    public static final String z0(Bundle bundle, @qd.l String key) {
        Intrinsics.p(key, "key");
        return bundle.getString(key);
    }

    public final /* synthetic */ Bundle G0() {
        return this.f63044a;
    }

    public boolean equals(Object obj) {
        return g(this.f63044a, obj);
    }

    public int hashCode() {
        return this.f63044a.hashCode();
    }

    public String toString() {
        return F0(this.f63044a);
    }
}