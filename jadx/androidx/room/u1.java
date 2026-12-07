package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.annotation.c1;
import androidx.room.v2;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.m3;
import v3.e;

/* JADX INFO: compiled from: RoomDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000  2\u00020\u0001:\t~u\u0082\u0001y\u0085\u0001\u0019{B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0082\b¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J#\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\t2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b \u0010!J1\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u001a\u0010$\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\u0010\u0012\u0004\u0012\u00020#0\"H\u0017¢\u0006\u0004\b'\u0010(J1\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%2\u001a\u0010$\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\u0014\u0012\u0004\u0012\u00020#0\"H\u0017¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u001bH\u0015¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0015¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H$¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u000206H\u0000¢\u0006\u0004\b9\u00108J)\u0010:\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100%0\"H\u0015¢\u0006\u0004\b:\u0010;J)\u0010<\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140%0\"H\u0015¢\u0006\u0004\b<\u0010;J\u001d\u0010>\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\u00100=H\u0017¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\u00140=H\u0017¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020\tH'¢\u0006\u0004\bA\u0010\u0003J+\u0010G\u001a\u00020\t2\u0006\u0010C\u001a\u00020B2\u0012\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020E0D\"\u00020EH\u0005¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010J\u001a\u00020\tH\u0017¢\u0006\u0004\bJ\u0010\u0003J\u000f\u0010K\u001a\u00020\tH\u0017¢\u0006\u0004\bK\u0010\u0003JB\u0010R\u001a\u00028\u0000\"\u0004\b\u0000\u0010L2\u0006\u0010M\u001a\u00020B2\"\u0010Q\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020O\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000P\u0012\u0006\u0012\u0004\u0018\u00010\u00010NH\u0087@¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020BH\u0007¢\u0006\u0004\bT\u0010UJ+\u0010Y\u001a\u00020X2\u0006\u0010V\u001a\u00020E2\u0012\u0010W\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010DH\u0016¢\u0006\u0004\bY\u0010ZJ#\u0010^\u001a\u00020X2\u0006\u0010V\u001a\u00020[2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\\H\u0017¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020a2\u0006\u0010`\u001a\u00020EH\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\tH\u0017¢\u0006\u0004\bd\u0010\u0003J\u000f\u0010e\u001a\u00020\tH\u0017¢\u0006\u0004\be\u0010\u0003J\u000f\u0010f\u001a\u00020\tH\u0017¢\u0006\u0004\bf\u0010\u0003J\u0017\u0010h\u001a\u00020\t2\u0006\u0010\r\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ#\u0010l\u001a\u00028\u0000\"\u0004\b\u0000\u0010j2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000kH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\t2\u0006\u0010o\u001a\u00020nH\u0015¢\u0006\u0004\bp\u0010qJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010s\u001a\u00020rH\u0005¢\u0006\u0004\bj\u0010tJ\u000f\u0010L\u001a\u00020BH\u0016¢\u0006\u0004\bL\u0010UR\u001e\u0010x\u001a\u0004\u0018\u00010n8\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\bu\u0010v\u0012\u0004\bw\u0010\u0003R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0019\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bJ\u0010\u0089\u0001R\u001f\u0010\u008f\u0001\u001a\u00030\u008b\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bK\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0091\u0001\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bd\u0010\u0090\u0001R(\u0010\u0095\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010%8\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0005\bA\u0010\u0093\u0001\u0012\u0005\b\u0094\u0001\u0010\u0003R\u001b\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010\u0097\u0001R\"\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0099\u00018G¢\u0006\u000f\n\u0005\bb\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R'\u0010 \u0001\u001a\u0013\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u0004\u0012\u00020\u00010\u009e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010\u009f\u0001R(\u0010¥\u0001\u001a\u00020B8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¡\u0001\u0010\u0090\u0001\u001a\u0005\b¢\u0001\u0010U\"\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010§\u0001\u001a\u00020B8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010UR\u0016\u0010ª\u0001\u001a\u0004\u0018\u00010E8G¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030\u0081\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0018\u0010¯\u0001\u001a\u00030\u0081\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¬\u0001R\u0016\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001R\u0015\u0010µ\u0001\u001a\u00030²\u00018G¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001R\u0016\u0010·\u0001\u001a\u0002008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u00102R0\u0010¹\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140%0\"8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010;R\u0016\u0010»\u0001\u001a\u00020B8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010UR\u0016\u0010¼\u0001\u001a\u00020B8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010UR\u0016\u0010¾\u0001\u001a\u00020B8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b½\u0001\u0010U¨\u0006¿\u0001"}, d2 = {"Landroidx/room/u1;", "", "<init>", "()V", "Lv3/e;", "T", "openHelper", "p0", "(Lv3/e;)Lv3/e;", "", "b0", "U", "Lkotlin/Function0;", "body", "i0", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/lang/Class;", "klass", "N", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "O", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "kclass", "converter", "g", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)V", "Landroidx/room/p;", "configuration", "S", "(Landroidx/room/p;)V", "Landroidx/room/p1;", "p", "(Landroidx/room/p;)Landroidx/room/p1;", "", "Landroidx/room/migration/a;", "autoMigrationSpecs", "", "Landroidx/room/migration/b;", "u", "(Ljava/util/Map;)Ljava/util/List;", "n", "config", "s", "(Landroidx/room/p;)Lv3/e;", "Landroidx/room/d2;", "r", "()Landroidx/room/d2;", "Landroidx/room/s0;", "q", "()Landroidx/room/s0;", "Lkotlinx/coroutines/r0;", "w", "()Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "D", "()Lkotlin/coroutines/CoroutineContext;", "L", "J", "()Ljava/util/Map;", "H", "", "G", "()Ljava/util/Set;", "F", "k", "", "hasForeignKeys", "", "", "tableNames", "c0", "(Z[Ljava/lang/String;)V", "l", "h", "i", "R", "isReadOnly", "Lkotlin/Function2;", "Landroidx/room/v2;", "Lkotlin/coroutines/Continuation;", "block", "q0", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "()Z", "query", "args", "Landroid/database/Cursor;", "d0", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lv3/g;", "Landroid/os/CancellationSignal;", "signal", "f0", "(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "sql", "Lv3/i;", "m", "(Ljava/lang/String;)Lv3/i;", "j", "t", "n0", "Ljava/lang/Runnable;", "j0", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "h0", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lv3/d;", "db", "W", "(Lv3/d;)V", "Lu3/c;", "connection", "(Lu3/c;)V", "a", "Lv3/d;", "A", "mDatabase", "b", "Landroidx/room/p;", "c", "Lkotlinx/coroutines/r0;", "coroutineScope", "d", "Lkotlin/coroutines/CoroutineContext;", "transactionContext", "Ljava/util/concurrent/Executor;", "e", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "f", "internalTransactionExecutor", "Landroidx/room/p1;", "connectionManager", "Landroidx/room/s0;", "internalTracker", "Lo3/c;", "Lo3/c;", "v", "()Lo3/c;", "closeBarrier", "Z", "allowMainThreadQueries", "Landroidx/room/u1$b;", "Ljava/util/List;", "z", "mCallbacks", "Landroidx/room/support/b;", "Landroidx/room/support/b;", "autoCloser", "Ljava/lang/ThreadLocal;", "Ljava/lang/ThreadLocal;", "K", "()Ljava/lang/ThreadLocal;", "suspendingTransactionContext", "", "Ljava/util/Map;", "typeConverters", "o", "P", "o0", "(Z)V", "useTempTrackingTable", "a0", "isThreadInSuspendingTransaction", "C", "()Ljava/lang/String;", "path", "E", "()Ljava/util/concurrent/Executor;", "queryExecutor", "M", "transactionExecutor", "B", "()Lv3/e;", "Lu3/d;", "x", "()Lu3/d;", "driver", "y", "invalidationTracker", "I", "requiredTypeConverterClassesMap", "Y", "isOpen", "isOpenInternal", "X", "isMainThread", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2191:1\n379#1,15:2193\n379#1,15:2208\n1#2:2192\n480#3:2223\n426#3:2224\n1252#4,4:2225\n1193#4,2:2229\n1267#4,2:2231\n1563#4:2233\n1634#4,3:2234\n1270#4:2237\n1563#4:2238\n1634#4,3:2239\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n*L\n287#1:2193,15\n291#1:2208,15\n364#1:2223\n364#1:2224\n364#1:2225,4\n474#1:2229,2\n474#1:2231,2\n475#1:2233\n475#1:2234,3\n474#1:2237\n502#1:2238\n502#1:2239,3\n*E\n"})
public abstract class u1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final c f62771p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int f62772q = 999;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    @JvmField
    protected volatile v3.d f62773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f62774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kotlinx.coroutines.r0 f62775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CoroutineContext f62776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Executor f62777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f62778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p1 f62779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private s0 f62780h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @JvmField
    protected List<? extends b> f62783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private androidx.room.support.b f62784l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final o3.c f62781i = new o3.c(new h(this));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final ThreadLocal<CoroutineContext> f62785m = new ThreadLocal<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Map<KClass<?>, Object> f62786n = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f62787o = true;

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/room/u1$b;", "", "<init>", "()V", "Lv3/d;", "db", "", "b", "(Lv3/d;)V", "Lu3/c;", "connection", "a", "(Lu3/c;)V", "d", "c", "f", "e", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b {
        public void a(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            if (connection instanceof androidx.sqlite.driver.d) {
                b(((androidx.sqlite.driver.d) connection).a());
            }
        }

        public void b(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
        }

        public void c(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            if (connection instanceof androidx.sqlite.driver.d) {
                d(((androidx.sqlite.driver.d) connection).a());
            }
        }

        public void d(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
        }

        public void e(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            if (connection instanceof androidx.sqlite.driver.d) {
                f(((androidx.sqlite.driver.d) connection).a());
            }
        }

        public void f(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/u1$c;", "", "<init>", "()V", "", "MAX_BIND_PARAMETER_CNT", "I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Landroidx/room/u1$d;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)Landroidx/room/u1$d;", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d AUTOMATIC = new d("AUTOMATIC", 0);
        public static final d TRUNCATE = new d("TRUNCATE", 1);
        public static final d WRITE_AHEAD_LOGGING = new d("WRITE_AHEAD_LOGGING", 2);

        static {
            d[] dVarArrA = a();
            $VALUES = dVarArrA;
            $ENTRIES = EnumEntriesKt.c(dVarArrA);
        }

        private d(String str, int i10) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{AUTOMATIC, TRUNCATE, WRITE_AHEAD_LOGGING};
        }

        @qd.l
        public static EnumEntries<d> b() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        @qd.l
        public final d c(@qd.l Context context) {
            Intrinsics.p(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u00100\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010 \u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001f\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u0011H\u0000¢\u0006\u0004\b \u0010!J7\u0010\"\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001f\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\"\u0010!R,\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%¨\u0006&"}, d2 = {"Landroidx/room/u1$e;", "", "<init>", "()V", "", "Landroidx/room/migration/b;", "migrations", "", "c", "([Landroidx/room/migration/b;)V", "", "b", "(Ljava/util/List;)V", "migration", "a", "(Landroidx/room/migration/b;)V", "", "", "f", "()Ljava/util/Map;", "start", "end", "e", "(II)Ljava/util/List;", "startVersion", "endVersion", "", "d", "(II)Z", "migrationStart", "Lkotlin/Pair;", "", "h", "(I)Lkotlin/Pair;", "g", "", "Ljava/util/TreeMap;", "Ljava/util/Map;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$MigrationContainer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2191:1\n13472#2,2:2192\n1869#3,2:2194\n384#4,7:2196\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$MigrationContainer\n*L\n1830#1:2192,2\n1840#1:2194,2\n1853#1:2196,7\n*E\n"})
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Map<Integer, TreeMap<Integer, androidx.room.migration.b>> f62814a = new LinkedHashMap();

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final void a(@qd.l androidx.room.migration.b migration) {
            Intrinsics.p(migration, "migration");
            int i10 = migration.f62466a;
            int i11 = migration.f62467b;
            Map<Integer, TreeMap<Integer, androidx.room.migration.b>> map = this.f62814a;
            Integer numValueOf = Integer.valueOf(i10);
            TreeMap<Integer, androidx.room.migration.b> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, androidx.room.migration.b> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i11)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i11), migration);
        }

        public void b(@qd.l List<? extends androidx.room.migration.b> migrations) {
            Intrinsics.p(migrations, "migrations");
            Iterator<T> it = migrations.iterator();
            while (it.hasNext()) {
                a((androidx.room.migration.b) it.next());
            }
        }

        public void c(@qd.l androidx.room.migration.b... migrations) {
            Intrinsics.p(migrations, "migrations");
            for (androidx.room.migration.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean d(int i10, int i11) {
            return androidx.room.util.l.a(this, i10, i11);
        }

        @qd.m
        public List<androidx.room.migration.b> e(int i10, int i11) {
            return androidx.room.util.l.b(this, i10, i11);
        }

        @qd.l
        public Map<Integer, Map<Integer, androidx.room.migration.b>> f() {
            return this.f62814a;
        }

        @qd.m
        public final Pair<Map<Integer, androidx.room.migration.b>, Iterable<Integer>> g(int i10) {
            TreeMap<Integer, androidx.room.migration.b> treeMap = this.f62814a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return new Pair<>(treeMap, treeMap.descendingKeySet());
        }

        @qd.m
        public final Pair<Map<Integer, androidx.room.migration.b>, Iterable<Integer>> h(int i10) {
            TreeMap<Integer, androidx.room.migration.b> treeMap = this.f62814a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return new Pair<>(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/room/u1$f;", "", "<init>", "()V", "Lv3/d;", "db", "", "a", "(Lv3/d;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class f {
        public void a(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/room/u1$g;", "", "", "sqlQuery", "", "bindArgs", "", "a", "(Ljava/lang/String;Ljava/util/List;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface g {
        void a(@qd.l String str, @qd.l List<? extends Object> list);
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, u1.class, "onClosed", "onClosed()V", 0);
        }

        public final void i() {
            ((u1) this.receiver).b0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function2<Function1<? super Continuation<? super Object>, ? extends Object>, Continuation<? super Object>, Object>, SuspendFunction {
        i(Object obj) {
            super(2, obj, y1.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<Object> continuation) {
            return y1.c((u1) this.receiver, function1, continuation);
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function2<Function1<? super Continuation<? super Object>, ? extends Object>, Continuation<? super Object>, Object>, SuspendFunction {
        j(Object obj) {
            super(2, obj, y1.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<Object> continuation) {
            return y1.c((u1) this.receiver, function1, continuation);
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1", f = "RoomDatabase.android.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62815a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f62817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String[] f62818d;

        /* JADX INFO: compiled from: RoomDatabase.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/v2;", "connection", "", "<anonymous>", "(Landroidx/room/v2;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1$1", f = "RoomDatabase.android.kt", i = {0, 1, 2, 3, 4}, l = {532, 533, 535, 541, 542, 543}, m = "invokeSuspend", n = {"connection", "connection", "connection", "connection", "connection"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
        static final class a extends SuspendLambda implements Function2<v2, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62819a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62820b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u1 f62821c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f62822d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String[] f62823e;

            /* JADX INFO: renamed from: androidx.room.u1$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RoomDatabase.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/room/u2;", "", "<anonymous>", "(Landroidx/room/u2;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1$1$1", f = "RoomDatabase.android.kt", i = {0, 1, 1}, l = {537, 539}, m = "invokeSuspend", n = {"$this$withTransaction", "$this$withTransaction", "$this$forEach$iv"}, s = {"L$0", "L$0", "L$1"})
            @SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$performClear$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2191:1\n13472#2,2:2192\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$performClear$1$1$1\n*L\n539#1:2192,2\n*E\n"})
            static final class C0589a extends SuspendLambda implements Function2<u2<Unit>, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f62824a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f62825b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f62826c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f62827d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private /* synthetic */ Object f62828e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ boolean f62829f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ String[] f62830g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0589a(boolean z10, String[] strArr, Continuation<? super C0589a> continuation) {
                    super(2, continuation);
                    this.f62829f = z10;
                    this.f62830g = strArr;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0589a c0589a = new C0589a(this.f62829f, this.f62830g, continuation);
                    c0589a.f62828e = obj;
                    return c0589a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
                
                    if (androidx.room.x2.d(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
                
                    if (androidx.room.x2.d(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0067 -> B:20:0x006a). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    u2 u2Var;
                    u2 u2Var2;
                    int length;
                    int i10;
                    String[] strArr;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = this.f62827d;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        u2Var = (u2) this.f62828e;
                        if (this.f62829f) {
                            this.f62828e = u2Var;
                            this.f62827d = 1;
                        }
                    } else if (i11 == 1) {
                        u2Var = (u2) this.f62828e;
                        ResultKt.n(obj);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        length = this.f62826c;
                        i10 = this.f62825b;
                        strArr = (String[]) this.f62824a;
                        u2Var2 = (u2) this.f62828e;
                        ResultKt.n(obj);
                        i10++;
                        if (i10 < length) {
                            return Unit.f107790a;
                        }
                        String strA = a0.c.a("DELETE FROM `", strArr[i10], '`');
                        this.f62828e = u2Var2;
                        this.f62824a = strArr;
                        this.f62825b = i10;
                        this.f62826c = length;
                        this.f62827d = 2;
                    }
                    String[] strArr2 = this.f62830g;
                    u2Var2 = u2Var;
                    length = strArr2.length;
                    i10 = 0;
                    strArr = strArr2;
                    if (i10 < length) {
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(u2<Unit> u2Var, Continuation<? super Unit> continuation) {
                    return ((C0589a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u1 u1Var, boolean z10, String[] strArr, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62821c = u1Var;
                this.f62822d = z10;
                this.f62823e = strArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62821c, this.f62822d, this.f62823e, continuation);
                aVar.f62820b = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
            
                if (androidx.room.x2.d(r1, "VACUUM", r7) != r0) goto L35;
             */
            /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x006f A[PHI: r1
              0x006f: PHI (r1v7 androidx.room.v2) = (r1v4 androidx.room.v2), (r1v4 androidx.room.v2), (r1v9 androidx.room.v2) binds: [B:17:0x005b, B:19:0x006c, B:10:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[PHI: r1
              0x0086: PHI (r1v10 androidx.room.v2) = (r1v7 androidx.room.v2), (r1v12 androidx.room.v2) binds: [B:22:0x0083, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0092 A[PHI: r1 r8
              0x0092: PHI (r1v13 androidx.room.v2) = (r1v10 androidx.room.v2), (r1v15 androidx.room.v2) binds: [B:25:0x008f, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]
              0x0092: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x008f, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                v2 v2Var;
                v2.a aVar;
                C0589a c0589a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                switch (this.f62819a) {
                    case 0:
                        ResultKt.n(obj);
                        v2 v2Var2 = (v2) this.f62820b;
                        this.f62820b = v2Var2;
                        this.f62819a = 1;
                        Object objE = v2Var2.e(this);
                        if (objE != coroutineSingletons) {
                            v2Var = v2Var2;
                            obj = objE;
                            if (((Boolean) obj).booleanValue()) {
                                s0 s0VarY = this.f62821c.y();
                                this.f62820b = v2Var;
                                this.f62819a = 2;
                                if (s0VarY.L(this) != coroutineSingletons) {
                                    aVar = v2.a.IMMEDIATE;
                                    c0589a = new C0589a(this.f62822d, this.f62823e, null);
                                    this.f62820b = v2Var;
                                    this.f62819a = 3;
                                    if (v2Var.d(aVar, c0589a, this) != coroutineSingletons) {
                                        this.f62820b = v2Var;
                                        this.f62819a = 4;
                                        obj = v2Var.e(this);
                                        if (obj != coroutineSingletons) {
                                            if (!((Boolean) obj).booleanValue()) {
                                                this.f62820b = v2Var;
                                                this.f62819a = 5;
                                                if (x2.d(v2Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutineSingletons) {
                                                    this.f62820b = null;
                                                    this.f62819a = 6;
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            return Unit.f107790a;
                        }
                        return coroutineSingletons;
                    case 1:
                        v2Var = (v2) this.f62820b;
                        ResultKt.n(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                        return Unit.f107790a;
                    case 2:
                        v2Var = (v2) this.f62820b;
                        ResultKt.n(obj);
                        aVar = v2.a.IMMEDIATE;
                        c0589a = new C0589a(this.f62822d, this.f62823e, null);
                        this.f62820b = v2Var;
                        this.f62819a = 3;
                        if (v2Var.d(aVar, c0589a, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 3:
                        v2Var = (v2) this.f62820b;
                        ResultKt.n(obj);
                        this.f62820b = v2Var;
                        this.f62819a = 4;
                        obj = v2Var.e(this);
                        if (obj != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 4:
                        v2Var = (v2) this.f62820b;
                        ResultKt.n(obj);
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        return Unit.f107790a;
                    case 5:
                        v2Var = (v2) this.f62820b;
                        ResultKt.n(obj);
                        this.f62820b = null;
                        this.f62819a = 6;
                        break;
                    case 6:
                        ResultKt.n(obj);
                        this.f62821c.y().E();
                        return Unit.f107790a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(v2 v2Var, Continuation<? super Unit> continuation) {
                return ((a) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(boolean z10, String[] strArr, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f62817c = z10;
            this.f62818d = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u1.this.new k(this.f62817c, this.f62818d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62815a;
            if (i10 == 0) {
                ResultKt.n(obj);
                p1 p1Var = u1.this.f62779g;
                if (p1Var == null) {
                    Intrinsics.S("connectionManager");
                    throw null;
                }
                a aVar = new a(u1.this, this.f62817c, this.f62818d, null);
                this.f62815a = 1;
                if (p1Var.C(false, aVar, this) == coroutineSingletons) {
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
            return ((k) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is always null and will be removed in a future version.")
    protected static /* synthetic */ void A() {
    }

    private final void T() {
        h();
        v3.d writableDatabase = B().getWritableDatabase();
        if (!writableDatabase.h0()) {
            y().M();
        }
        if (writableDatabase.E4()) {
            writableDatabase.T0();
        } else {
            writableDatabase.u0();
        }
    }

    private final void U() {
        B().getWritableDatabase().l3();
        if (R()) {
            return;
        }
        y().F();
    }

    private final boolean a0() {
        CoroutineContext coroutineContext = this.f62785m.get();
        return (coroutineContext != null ? (r2) coroutineContext.e(r2.f62586b) : null) != null;
    }

    public static Object b(Callable callable) {
        return callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        kotlinx.coroutines.r0 r0Var = this.f62775c;
        if (r0Var == null) {
            Intrinsics.S("coroutineScope");
            throw null;
        }
        kotlinx.coroutines.s0.f(r0Var, null, 1, null);
        y().K();
        p1 p1Var = this.f62779g;
        if (p1Var != null) {
            p1Var.G();
        } else {
            Intrinsics.S("connectionManager");
            throw null;
        }
    }

    public static Unit d(Runnable runnable) {
        runnable.run();
        return Unit.f107790a;
    }

    public static /* synthetic */ Cursor g0(u1 u1Var, v3.g gVar, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return u1Var.f0(gVar, cancellationSignal);
    }

    private final <T> T i0(final Function0<? extends T> function0) {
        if (!Q()) {
            return (T) androidx.room.util.c.h(this, false, true, new Function1() { // from class: androidx.room.t1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return u1.m0(function0, (u3.c) obj);
                }
            });
        }
        j();
        try {
            T tInvoke = function0.invoke();
            n0();
            return tInvoke;
        } finally {
            t();
        }
    }

    private static final Unit k0(Runnable runnable) {
        runnable.run();
        return Unit.f107790a;
    }

    private static final Object l0(Callable callable) {
        return callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m0(Function0 function0, u3.c it) {
        Intrinsics.p(it, "it");
        return function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v3.e o(u1 u1Var, p config) {
        Intrinsics.p(config, "config");
        return u1Var.s(config);
    }

    private final <T extends v3.e> T p0(v3.e eVar) {
        if (eVar == null) {
            return null;
        }
        Intrinsics.P();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is always null and will be removed in a future version.")
    protected static /* synthetic */ void z() {
    }

    @qd.l
    public v3.e B() {
        p1 p1Var = this.f62779g;
        if (p1Var == null) {
            Intrinsics.S("connectionManager");
            throw null;
        }
        v3.e eVarI = p1Var.I();
        if (eVarI != null) {
            return eVarI;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final String C() {
        p pVar = this.f62774b;
        if (pVar == null) {
            Intrinsics.S("configuration");
            throw null;
        }
        String str = pVar.f62478b;
        if (str == null) {
            return null;
        }
        if (pVar != null) {
            return pVar.f62477a.getDatabasePath(str).getPath();
        }
        Intrinsics.S("configuration");
        throw null;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final CoroutineContext D() {
        kotlinx.coroutines.r0 r0Var = this.f62775c;
        if (r0Var != null) {
            return r0Var.getCoroutineContext();
        }
        Intrinsics.S("coroutineScope");
        throw null;
    }

    @qd.l
    public Executor E() {
        Executor executor = this.f62777e;
        if (executor != null) {
            return executor;
        }
        Intrinsics.S("internalQueryExecutor");
        throw null;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public Set<KClass<? extends androidx.room.migration.a>> F() {
        Set<Class<? extends androidx.room.migration.a>> setG = G();
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(setG, 10));
        Iterator<T> it = setG.iterator();
        while (it.hasNext()) {
            arrayList.add(JvmClassMappingKt.i((Class) it.next()));
        }
        return CollectionsKt.f6(arrayList);
    }

    @Deprecated(message = "No longer implemented by generated")
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public Set<Class<? extends androidx.room.migration.a>> G() {
        return EmptySet.f107857a;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected Map<KClass<?>, List<KClass<?>>> H() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = J().entrySet();
        int iJ = MapsKt.j(CollectionsKt.d0(setEntrySet, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            KClass kClassI = JvmClassMappingKt.i(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(JvmClassMappingKt.i((Class) it2.next()));
            }
            Pair pair = new Pair(kClassI, arrayList);
            linkedHashMap.put(pair.e(), pair.f());
        }
        return linkedHashMap;
    }

    @qd.l
    public final Map<KClass<?>, List<KClass<?>>> I() {
        return H();
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected Map<Class<?>, List<Class<?>>> J() {
        return MapsKt.z();
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final ThreadLocal<CoroutineContext> K() {
        return this.f62785m;
    }

    @qd.l
    public final CoroutineContext L() {
        CoroutineContext coroutineContext = this.f62776d;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.S("transactionContext");
        throw null;
    }

    @qd.l
    public Executor M() {
        Executor executor = this.f62778f;
        if (executor != null) {
            return executor;
        }
        Intrinsics.S("internalTransactionExecutor");
        throw null;
    }

    @Deprecated(message = "No longer called by generated implementation")
    @qd.m
    public <T> T N(@qd.l Class<T> klass) {
        Intrinsics.p(klass, "klass");
        return (T) this.f62786n.get(Reflection.d(klass));
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public final <T> T O(@qd.l KClass<T> klass) {
        Intrinsics.p(klass, "klass");
        T t10 = (T) this.f62786n.get(klass);
        Intrinsics.n(t10, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t10;
    }

    public final boolean P() {
        return this.f62787o;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean Q() {
        p1 p1Var = this.f62779g;
        if (p1Var != null) {
            return p1Var.I() != null;
        }
        Intrinsics.S("connectionManager");
        throw null;
    }

    public boolean R() {
        return Z() && B().getWritableDatabase().h0();
    }

    @androidx.annotation.i
    public void S(@qd.l p configuration) {
        CoroutineContext coroutineContext;
        Intrinsics.p(configuration, "configuration");
        this.f62774b = configuration;
        this.f62787o = configuration.e();
        this.f62779g = p(configuration);
        this.f62780h = q();
        x1.c(this, configuration);
        x1.e(this, configuration);
        CoroutineContext coroutineContext2 = configuration.f62498v;
        if (coroutineContext2 != null) {
            CoroutineContext.Element elementE = coroutineContext2.e(ContinuationInterceptor.X1);
            Intrinsics.n(elementE, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            kotlinx.coroutines.m0 m0Var = (kotlinx.coroutines.m0) elementE;
            Executor executorB = kotlinx.coroutines.z1.b(m0Var);
            this.f62777e = executorB;
            this.f62778f = new t2(executorB);
            this.f62775c = kotlinx.coroutines.s0.a(configuration.f62498v.P(m3.a((kotlinx.coroutines.m2) configuration.f62498v.e(kotlinx.coroutines.m2.Z1))));
            if (Q()) {
                kotlinx.coroutines.r0 r0Var = this.f62775c;
                if (r0Var == null) {
                    Intrinsics.S("coroutineScope");
                    throw null;
                }
                coroutineContext = r0Var.getCoroutineContext().P(m0Var.K0(1));
            } else {
                kotlinx.coroutines.r0 r0Var2 = this.f62775c;
                if (r0Var2 == null) {
                    Intrinsics.S("coroutineScope");
                    throw null;
                }
                coroutineContext = r0Var2.getCoroutineContext();
            }
            this.f62776d = coroutineContext;
        } else {
            this.f62777e = configuration.f62484h;
            this.f62778f = new t2(configuration.f62485i);
            Executor executor = this.f62777e;
            if (executor == null) {
                Intrinsics.S("internalQueryExecutor");
                throw null;
            }
            kotlinx.coroutines.r0 r0VarA = kotlinx.coroutines.s0.a(kotlinx.coroutines.z1.c(executor).P(m3.c(null, 1, null)));
            this.f62775c = r0VarA;
            CoroutineContext coroutineContext3 = ((kotlinx.coroutines.internal.h) r0VarA).getCoroutineContext();
            Executor executor2 = this.f62778f;
            if (executor2 == null) {
                Intrinsics.S("internalTransactionExecutor");
                throw null;
            }
            this.f62776d = coroutineContext3.P(kotlinx.coroutines.z1.c(executor2));
        }
        this.f62782j = configuration.f62482f;
        p1 p1Var = this.f62779g;
        if (p1Var == null) {
            Intrinsics.S("connectionManager");
            throw null;
        }
        v3.e eVarI = p1Var.I();
        if (eVarI != null) {
            while (!(eVarI instanceof androidx.room.support.x)) {
                if (!(eVarI instanceof r)) {
                    eVarI = null;
                    break;
                }
                eVarI = ((r) eVarI).c();
            }
        } else {
            eVarI = null;
            break;
        }
        androidx.room.support.x xVar = (androidx.room.support.x) eVarI;
        if (xVar != null) {
            xVar.e(configuration);
        }
        p1 p1Var2 = this.f62779g;
        if (p1Var2 == null) {
            Intrinsics.S("connectionManager");
            throw null;
        }
        v3.e eVarI2 = p1Var2.I();
        if (eVarI2 != null) {
            while (!(eVarI2 instanceof androidx.room.support.p)) {
                if (!(eVarI2 instanceof r)) {
                    eVarI2 = null;
                    break;
                }
                eVarI2 = ((r) eVarI2).c();
            }
        } else {
            eVarI2 = null;
            break;
        }
        androidx.room.support.p pVar = (androidx.room.support.p) eVarI2;
        if (pVar != null) {
            this.f62784l = pVar.a();
            androidx.room.support.b bVarA = pVar.a();
            kotlinx.coroutines.r0 r0Var3 = this.f62775c;
            if (r0Var3 == null) {
                Intrinsics.S("coroutineScope");
                throw null;
            }
            bVarA.m(r0Var3);
            y().J(pVar.a());
        }
        if (configuration.f62486j != null) {
            if (configuration.f62478b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            y().w(configuration.f62477a, configuration.f62478b, configuration.f62486j);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected final void V(@qd.l u3.c connection) {
        Intrinsics.p(connection, "connection");
        y().x(connection);
    }

    @Deprecated(message = "No longer called by generated")
    protected void W(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        V(new androidx.sqlite.driver.d(db2));
    }

    public final boolean X() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean Y() {
        androidx.room.support.b bVar = this.f62784l;
        if (bVar != null) {
            return bVar.o();
        }
        p1 p1Var = this.f62779g;
        if (p1Var != null) {
            return p1Var.L();
        }
        Intrinsics.S("connectionManager");
        throw null;
    }

    public final boolean Z() {
        androidx.room.support.b bVar = this.f62784l;
        if (bVar != null) {
            v3.d dVarJ = bVar.j();
            if (dVarJ != null) {
                return dVarJ.isOpen();
            }
            return false;
        }
        p1 p1Var = this.f62779g;
        if (p1Var != null) {
            return p1Var.L();
        }
        Intrinsics.S("connectionManager");
        throw null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected final void c0(boolean z10, @qd.l String... tableNames) {
        Intrinsics.p(tableNames, "tableNames");
        h();
        i();
        androidx.room.coroutines.t.a(new k(z10, tableNames, null));
    }

    @qd.l
    public Cursor d0(@qd.l String query, @qd.m Object[] objArr) {
        Intrinsics.p(query, "query");
        h();
        i();
        return B().getWritableDatabase().S3(new v3.b(query, objArr));
    }

    @JvmOverloads
    @qd.l
    public final Cursor e0(@qd.l v3.g query) {
        Intrinsics.p(query, "query");
        return g0(this, query, null, 2, null);
    }

    @JvmOverloads
    @qd.l
    public Cursor f0(@qd.l v3.g query, @qd.m CancellationSignal cancellationSignal) {
        Intrinsics.p(query, "query");
        h();
        i();
        return cancellationSignal != null ? B().getWritableDatabase().S1(query, cancellationSignal) : B().getWritableDatabase().S3(query);
    }

    public final void g(@qd.l KClass<?> kclass, @qd.l Object converter) {
        Intrinsics.p(kclass, "kclass");
        Intrinsics.p(converter, "converter");
        this.f62786n.put(kclass, converter);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void h() {
        if (!this.f62782j && X()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public <V> V h0(@qd.l final Callable<V> body) {
        Intrinsics.p(body, "body");
        return (V) i0(new Function0() { // from class: androidx.room.s1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return body.call();
            }
        });
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void i() {
        if (Q() && !R() && a0()) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated(message = "beginTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void j() {
        h();
        T();
    }

    public void j0(@qd.l final Runnable body) {
        Intrinsics.p(body, "body");
        i0(new Function0() { // from class: androidx.room.q1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                body.run();
                return Unit.f107790a;
            }
        });
    }

    @androidx.annotation.n1
    public abstract void k();

    public void l() {
        this.f62781i.b();
    }

    @qd.l
    public v3.i m(@qd.l String sql) {
        Intrinsics.p(sql, "sql");
        h();
        i();
        return B().getWritableDatabase().W3(sql);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public List<androidx.room.migration.b> n(@qd.l Map<KClass<? extends androidx.room.migration.a>, ? extends androidx.room.migration.a> autoMigrationSpecs) {
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.j(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(JvmClassMappingKt.e((KClass) entry.getKey()), entry.getValue());
        }
        return u(linkedHashMap);
    }

    @Deprecated(message = "setTransactionSuccessful() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void n0() {
        B().getWritableDatabase().d3();
    }

    public final void o0(boolean z10) {
        this.f62787o = z10;
    }

    @qd.l
    public final p1 p(@qd.l p configuration) {
        c2 c2Var;
        Intrinsics.p(configuration, "configuration");
        try {
            d2 d2VarR = r();
            Intrinsics.n(d2VarR, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            c2Var = (c2) d2VarR;
        } catch (NotImplementedError unused) {
            c2Var = null;
        }
        return c2Var == null ? new p1(configuration, (Function1<? super p, ? extends v3.e>) new Function1() { // from class: androidx.room.r1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u1.o(this.f62585a, (p) obj);
            }
        }, new i(this)) : new p1(configuration, c2Var, new j(this));
    }

    @qd.l
    protected abstract s0 q();

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final <R> Object q0(boolean z10, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        p1 p1Var = this.f62779g;
        if (p1Var != null) {
            return p1Var.C(z10, function2, continuation);
        }
        Intrinsics.S("connectionManager");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    protected d2 r() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "No longer implemented by generated")
    @qd.l
    protected v3.e s(@qd.l p config) {
        Intrinsics.p(config, "config");
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    @Deprecated(message = "endTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void t() {
        U();
    }

    @qd.l
    @JvmSuppressWildcards
    @Deprecated(message = "No longer implemented by generated")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public List<androidx.room.migration.b> u(@qd.l Map<Class<? extends androidx.room.migration.a>, androidx.room.migration.a> autoMigrationSpecs) {
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
        return EmptyList.f107855a;
    }

    @qd.l
    public final o3.c v() {
        return this.f62781i;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final kotlinx.coroutines.r0 w() {
        kotlinx.coroutines.r0 r0Var = this.f62775c;
        if (r0Var != null) {
            return r0Var;
        }
        Intrinsics.S("coroutineScope");
        throw null;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final u3.d x() {
        p pVar = this.f62774b;
        if (pVar == null) {
            Intrinsics.S("configuration");
            throw null;
        }
        u3.d dVar = pVar.f62497u;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException("No SQLiteDriver was configured with Room.");
    }

    @qd.l
    public s0 y() {
        s0 s0Var = this.f62780h;
        if (s0Var != null) {
            return s0Var;
        }
        Intrinsics.S("internalTracker");
        throw null;
    }

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0011\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B9\b\u0011\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB)\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0017¢\u0006\u0004\b \u0010!J+\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\t\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J)\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'\"\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b0\u00101J\u001d\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b:\u00109J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b;\u00101J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010=\u001a\u00020<H\u0017¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0017¢\u0006\u0004\b@\u00101J\u001b\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0017¢\u0006\u0004\bE\u00101J\u001b\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bF\u0010DJ!\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\u0010I\u001a\u00020G\"\u00020HH\u0017¢\u0006\u0004\bJ\u0010KJ)\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010B\u001a\u00020A2\n\u0010I\u001a\u00020G\"\u00020HH\u0016¢\u0006\u0004\bL\u0010MJ\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0014\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ%\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010R\u001a\u00020Q2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bS\u0010TJ#\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020U2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010X\u001a\u00020\u0003H\u0016¢\u0006\u0004\bY\u0010ZJ'\u0010_\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0001\u0010\\\u001a\u00020[2\u0006\u0010^\u001a\u00020]H\u0017¢\u0006\u0004\b_\u0010`J\u001b\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010b\u001a\u00020a¢\u0006\u0004\bc\u0010dJ\u001b\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020U¢\u0006\u0004\be\u0010fJ\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010g\u001a\u00020AH\u0007¢\u0006\u0004\bh\u0010DJ\u000f\u0010i\u001a\u00028\u0000H\u0016¢\u0006\u0004\bi\u0010jR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010kR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010lR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010mR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010nR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020N0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010rR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010tR\u0018\u0010v\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010wR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00030o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010pR\u0018\u0010z\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010uR\u0018\u0010{\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010uR\u0018\u0010}\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010|R\u0016\u0010\u007f\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010~R\u0017\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0080\u0001R\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010\u0081\u0001R\u0017\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bJ\u0010\u0083\u0001R\u0019\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010\u0084\u0001R\u0017\u0010\u0087\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010\u0086\u0001R\u001f\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010\u0089\u0001R\u001d\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b_\u0010\u0089\u0001R\u001b\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020,0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010pR\u0017\u0010\u008d\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010~R\u0017\u0010\u008e\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010~R\u0017\u0010\u008f\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010~R\u0019\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010mR\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bV\u0010\u0091\u0001R \u0010\u0094\u0001\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010\u0093\u0001R\u0019\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010\u0095\u0001R\u0019\u0010\u0096\u0001\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010wR\u0018\u0010\u0098\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010~¨\u0006\u0099\u0001"}, d2 = {"Landroidx/room/u1$a;", "Landroidx/room/u1;", "T", "", "Lkotlin/reflect/KClass;", "klass", "", "name", "Lkotlin/Function0;", "factory", "Landroid/content/Context;", "context", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroid/content/Context;)V", "Ljava/lang/Class;", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "databaseFilePath", "g", "(Ljava/lang/String;)Landroidx/room/u1$a;", "Landroidx/room/u1$f;", "callback", "h", "(Ljava/lang/String;Landroidx/room/u1$f;)Landroidx/room/u1$a;", "Ljava/io/File;", "databaseFile", "i", "(Ljava/io/File;)Landroidx/room/u1$a;", "j", "(Ljava/io/File;Landroidx/room/u1$f;)Landroidx/room/u1$a;", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "inputStreamCallable", "k", "(Ljava/util/concurrent/Callable;)Landroidx/room/u1$a;", "l", "(Ljava/util/concurrent/Callable;Landroidx/room/u1$f;)Landroidx/room/u1$a;", "Lv3/e$c;", "t", "(Lv3/e$c;)Landroidx/room/u1$a;", "", "Landroidx/room/migration/b;", "migrations", "c", "([Landroidx/room/migration/b;)Landroidx/room/u1$a;", "Landroidx/room/migration/a;", "autoMigrationSpec", "a", "(Landroidx/room/migration/a;)Landroidx/room/u1$a;", "e", "()Landroidx/room/u1$a;", "Landroidx/room/u1$d;", "journalMode", "x", "(Landroidx/room/u1$d;)Landroidx/room/u1$a;", "Ljava/util/concurrent/Executor;", "executor", "C", "(Ljava/util/concurrent/Executor;)Landroidx/room/u1$a;", "D", "m", "Landroid/content/Intent;", "invalidationServiceIntent", "y", "(Landroid/content/Intent;)Landroidx/room/u1$a;", "n", "", "dropAllTables", "o", "(Z)Landroidx/room/u1$a;", "r", "s", "", "", "startVersions", "q", "([I)Landroidx/room/u1$a;", "p", "(Z[I)Landroidx/room/u1$a;", "Landroidx/room/u1$b;", "b", "(Landroidx/room/u1$b;)Landroidx/room/u1$a;", "Landroidx/room/u1$g;", "queryCallback", "z", "(Landroidx/room/u1$g;Ljava/util/concurrent/Executor;)Landroidx/room/u1$a;", "Lkotlin/coroutines/CoroutineContext;", "A", "(Lkotlin/coroutines/CoroutineContext;Landroidx/room/u1$g;)Landroidx/room/u1$a;", "typeConverter", "d", "(Ljava/lang/Object;)Landroidx/room/u1$a;", "", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "u", "(JLjava/util/concurrent/TimeUnit;)Landroidx/room/u1$a;", "Lu3/d;", "driver", "v", "(Lu3/d;)Landroidx/room/u1$a;", "B", "(Lkotlin/coroutines/CoroutineContext;)Landroidx/room/u1$a;", "inMemory", "w", "f", "()Landroidx/room/u1;", "Lkotlin/reflect/KClass;", "Landroid/content/Context;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function0;", "", "Ljava/util/List;", "callbacks", "Landroidx/room/u1$f;", "prepackagedDatabaseCallback", "Landroidx/room/u1$g;", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Lkotlin/coroutines/CoroutineContext;", "queryCallbackCoroutineContext", "typeConverters", "queryExecutor", "transactionExecutor", "Lv3/e$c;", "supportOpenHelperFactory", "Z", "allowMainThreadQueries", "Landroidx/room/u1$d;", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "J", "Ljava/util/concurrent/TimeUnit;", "Landroidx/room/u1$e;", "Landroidx/room/u1$e;", "migrationContainer", "", "Ljava/util/Set;", "migrationsNotRequiredFrom", "migrationStartAndEndVersions", "autoMigrationSpecs", "requireMigration", "allowDestructiveMigrationOnDowngrade", "allowDestructiveMigrationForAllTables", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "Lu3/d;", "queryCoroutineContext", "E", "inMemoryTrackingTableMode", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2191:1\n1#2:2192\n*E\n"})
    public static class a<T extends u1> {

        @qd.m
        private File A;

        @qd.m
        private Callable<InputStream> B;

        @qd.m
        private u3.d C;

        @qd.m
        private CoroutineContext D;
        private boolean E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final KClass<T> f62788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Context f62789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final String f62790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private final Function0<T> f62791d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final List<b> f62792e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private f f62793f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private g f62794g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private Executor f62795h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private CoroutineContext f62796i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final List<Object> f62797j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private Executor f62798k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private Executor f62799l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private e.c f62800m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f62801n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.l
        private d f62802o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.m
        private Intent f62803p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f62804q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @qd.m
        private TimeUnit f62805r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @qd.l
        private final e f62806s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private Set<Integer> f62807t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @qd.l
        private final Set<Integer> f62808u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @qd.l
        private final List<androidx.room.migration.a> f62809v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f62810w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f62811x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f62812y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @qd.m
        private String f62813z;

        /* JADX WARN: Multi-variable type inference failed */
        @PublishedApi
        public a(@qd.l KClass<T> klass, @qd.m String str, @qd.m Function0<? extends T> function0, @qd.l Context context) {
            Intrinsics.p(klass, "klass");
            Intrinsics.p(context, "context");
            this.f62792e = new ArrayList();
            this.f62797j = new ArrayList();
            this.f62802o = d.AUTOMATIC;
            this.f62804q = -1L;
            this.f62806s = new e();
            this.f62807t = new LinkedHashSet();
            this.f62808u = new LinkedHashSet();
            this.f62809v = new ArrayList();
            this.f62810w = true;
            this.E = true;
            this.f62788a = klass;
            this.f62789b = context;
            this.f62790c = str;
            this.f62791d = function0;
        }

        @qd.l
        public final a<T> A(@qd.l CoroutineContext context, @qd.l g queryCallback) {
            Intrinsics.p(context, "context");
            Intrinsics.p(queryCallback, "queryCallback");
            this.f62794g = queryCallback;
            this.f62795h = null;
            this.f62796i = context;
            return this;
        }

        @qd.l
        public final a<T> B(@qd.l CoroutineContext context) {
            Intrinsics.p(context, "context");
            if (this.f62798k != null || this.f62799l != null) {
                throw new IllegalArgumentException("This builder has already been configured with an Executor. A RoomDatabase canonly be configured with either an Executor or a CoroutineContext.");
            }
            if (context.e(ContinuationInterceptor.X1) == null) {
                throw new IllegalArgumentException("It is required that the coroutine context contain a dispatcher.");
            }
            this.D = context;
            return this;
        }

        @qd.l
        public a<T> C(@qd.l Executor executor) {
            Intrinsics.p(executor, "executor");
            if (this.D != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.f62798k = executor;
            return this;
        }

        @qd.l
        public a<T> D(@qd.l Executor executor) {
            Intrinsics.p(executor, "executor");
            if (this.D != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.f62799l = executor;
            return this;
        }

        @qd.l
        public a<T> a(@qd.l androidx.room.migration.a autoMigrationSpec) {
            Intrinsics.p(autoMigrationSpec, "autoMigrationSpec");
            this.f62809v.add(autoMigrationSpec);
            return this;
        }

        @qd.l
        public a<T> b(@qd.l b callback) {
            Intrinsics.p(callback, "callback");
            this.f62792e.add(callback);
            return this;
        }

        @qd.l
        public a<T> c(@qd.l androidx.room.migration.b... migrations) {
            Intrinsics.p(migrations, "migrations");
            for (androidx.room.migration.b bVar : migrations) {
                this.f62808u.add(Integer.valueOf(bVar.f62466a));
                this.f62808u.add(Integer.valueOf(bVar.f62467b));
            }
            this.f62806s.c((androidx.room.migration.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        @qd.l
        public a<T> d(@qd.l Object typeConverter) {
            Intrinsics.p(typeConverter, "typeConverter");
            this.f62797j.add(typeConverter);
            return this;
        }

        @qd.l
        public a<T> e() {
            this.f62801n = true;
            return this;
        }

        @qd.l
        public T f() {
            e.c b0Var;
            e.c cVar;
            T tInvoke;
            CoroutineContext coroutineContextC;
            Executor executor = this.f62798k;
            if (executor == null && this.f62799l == null) {
                Executor executorG = androidx.arch.core.executor.c.g();
                this.f62799l = executorG;
                this.f62798k = executorG;
            } else if (executor != null && this.f62799l == null) {
                this.f62799l = executor;
            } else if (executor == null) {
                this.f62798k = this.f62799l;
            }
            x1.d(this.f62808u, this.f62807t);
            u3.d dVar = this.C;
            if (dVar == null && this.f62800m == null) {
                b0Var = new androidx.sqlite.db.framework.j();
            } else if (dVar == null) {
                b0Var = this.f62800m;
            } else {
                if (this.f62800m != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                b0Var = null;
            }
            long j10 = this.f62804q;
            boolean z10 = j10 > 0;
            boolean z11 = (this.f62813z == null && this.A == null && this.B == null) ? false : true;
            boolean z12 = this.f62794g != null;
            if (b0Var != null) {
                if (z10) {
                    if (this.f62790c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    TimeUnit timeUnit = this.f62805r;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    b0Var = new androidx.room.support.w(b0Var, new androidx.room.support.b(j10, timeUnit, null, 4, null));
                }
                if (z11) {
                    if (this.f62790c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.f62813z;
                    int i10 = str == null ? 0 : 1;
                    File file = this.A;
                    int i11 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.B;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    b0Var = new androidx.room.support.y(str, file, callable, b0Var);
                }
                if (z12) {
                    Executor executor2 = this.f62795h;
                    if (executor2 != null) {
                        coroutineContextC = kotlinx.coroutines.z1.c(executor2);
                    } else {
                        coroutineContextC = this.f62796i;
                        if (coroutineContextC == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                    kotlinx.coroutines.r0 r0VarA = kotlinx.coroutines.s0.a(coroutineContextC);
                    g gVar = this.f62794g;
                    if (gVar == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    b0Var = new androidx.room.support.b0(b0Var, r0VarA, gVar);
                }
                cVar = b0Var;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z10) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z11) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
                if (z12) {
                    throw new IllegalArgumentException("Query Callback is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.f62789b;
            String str2 = this.f62790c;
            e eVar = this.f62806s;
            List<b> list = this.f62792e;
            boolean z13 = this.f62801n;
            d dVarC = this.f62802o.c(context);
            Executor executor3 = this.f62798k;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor4 = this.f62799l;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            p pVar = new p(context, str2, cVar, eVar, list, z13, dVarC, executor3, executor4, this.f62803p, this.f62810w, this.f62811x, this.f62807t, this.f62813z, this.A, this.B, this.f62793f, this.f62797j, this.f62809v, this.f62812y, this.C, this.D);
            pVar.i(this.E);
            Function0<T> function0 = this.f62791d;
            if (function0 == null || (tInvoke = function0.invoke()) == null) {
                tInvoke = (T) androidx.room.util.j.b(JvmClassMappingKt.e(this.f62788a), null, 2, null);
            }
            tInvoke.S(pVar);
            return tInvoke;
        }

        @qd.l
        public a<T> g(@qd.l String databaseFilePath) {
            Intrinsics.p(databaseFilePath, "databaseFilePath");
            this.f62813z = databaseFilePath;
            return this;
        }

        @qd.l
        @SuppressLint({"BuilderSetStyle"})
        public a<T> h(@qd.l String databaseFilePath, @qd.l f callback) {
            Intrinsics.p(databaseFilePath, "databaseFilePath");
            Intrinsics.p(callback, "callback");
            this.f62793f = callback;
            this.f62813z = databaseFilePath;
            return this;
        }

        @qd.l
        public a<T> i(@qd.l File databaseFile) {
            Intrinsics.p(databaseFile, "databaseFile");
            this.A = databaseFile;
            return this;
        }

        @qd.l
        @SuppressLint({"BuilderSetStyle", "StreamFiles"})
        public a<T> j(@qd.l File databaseFile, @qd.l f callback) {
            Intrinsics.p(databaseFile, "databaseFile");
            Intrinsics.p(callback, "callback");
            this.f62793f = callback;
            this.A = databaseFile;
            return this;
        }

        @qd.l
        @SuppressLint({"BuilderSetStyle"})
        public a<T> k(@qd.l Callable<InputStream> inputStreamCallable) {
            Intrinsics.p(inputStreamCallable, "inputStreamCallable");
            this.B = inputStreamCallable;
            return this;
        }

        @qd.l
        @SuppressLint({"BuilderSetStyle", "LambdaLast"})
        public a<T> l(@qd.l Callable<InputStream> inputStreamCallable, @qd.l f callback) {
            Intrinsics.p(inputStreamCallable, "inputStreamCallable");
            Intrinsics.p(callback, "callback");
            this.f62793f = callback;
            this.B = inputStreamCallable;
            return this;
        }

        @qd.l
        public a<T> m() {
            this.f62803p = this.f62790c != null ? new Intent(this.f62789b, (Class<?>) MultiInstanceInvalidationService.class) : null;
            return this;
        }

        @Deprecated(message = "Replace by overloaded version with parameter to indicate if all tables should be dropped or not.", replaceWith = @ReplaceWith(expression = "fallbackToDestructiveMigration(false)", imports = {}))
        @qd.l
        public a<T> n() {
            this.f62810w = false;
            this.f62811x = true;
            return this;
        }

        @qd.l
        public final a<T> o(boolean z10) {
            this.f62810w = false;
            this.f62811x = true;
            this.f62812y = z10;
            return this;
        }

        @qd.l
        public a<T> p(boolean z10, @qd.l int... startVersions) {
            Intrinsics.p(startVersions, "startVersions");
            for (int i10 : startVersions) {
                this.f62807t.add(Integer.valueOf(i10));
            }
            this.f62812y = z10;
            return this;
        }

        @Deprecated(message = "Replace by overloaded version with parameter to indicate if all tables should be dropped or not.", replaceWith = @ReplaceWith(expression = "fallbackToDestructiveMigrationFrom(false, startVersions)", imports = {}))
        @qd.l
        public a<T> q(@qd.l int... startVersions) {
            Intrinsics.p(startVersions, "startVersions");
            for (int i10 : startVersions) {
                this.f62807t.add(Integer.valueOf(i10));
            }
            return this;
        }

        @Deprecated(message = "Replace by overloaded version with parameter to indicate if all tables should be dropped or not.", replaceWith = @ReplaceWith(expression = "fallbackToDestructiveMigrationOnDowngrade(false)", imports = {}))
        @qd.l
        public a<T> r() {
            this.f62810w = true;
            this.f62811x = true;
            return this;
        }

        @qd.l
        public final a<T> s(boolean z10) {
            this.f62810w = true;
            this.f62811x = true;
            this.f62812y = z10;
            return this;
        }

        @qd.l
        public a<T> t(@qd.m e.c cVar) {
            this.f62800m = cVar;
            return this;
        }

        @qd.l
        @e0
        public a<T> u(@androidx.annotation.g0(from = 0) long j10, @qd.l TimeUnit autoCloseTimeUnit) {
            Intrinsics.p(autoCloseTimeUnit, "autoCloseTimeUnit");
            if (j10 < 0) {
                throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
            }
            this.f62804q = j10;
            this.f62805r = autoCloseTimeUnit;
            return this;
        }

        @qd.l
        public final a<T> v(@qd.l u3.d driver) {
            Intrinsics.p(driver, "driver");
            this.C = driver;
            return this;
        }

        @qd.l
        @e0
        public final a<T> w(boolean z10) {
            this.E = z10;
            return this;
        }

        @qd.l
        public a<T> x(@qd.l d journalMode) {
            Intrinsics.p(journalMode, "journalMode");
            this.f62802o = journalMode;
            return this;
        }

        @qd.l
        @e0
        public a<T> y(@qd.l Intent invalidationServiceIntent) {
            Intrinsics.p(invalidationServiceIntent, "invalidationServiceIntent");
            if (this.f62790c == null) {
                invalidationServiceIntent = null;
            }
            this.f62803p = invalidationServiceIntent;
            return this;
        }

        @qd.l
        public a<T> z(@qd.l g queryCallback, @qd.l Executor executor) {
            Intrinsics.p(queryCallback, "queryCallback");
            Intrinsics.p(executor, "executor");
            this.f62794g = queryCallback;
            this.f62795h = executor;
            this.f62796i = null;
            return this;
        }

        public a(@qd.l Context context, @qd.l Class<T> klass, @qd.m String str) {
            Intrinsics.p(context, "context");
            Intrinsics.p(klass, "klass");
            this.f62792e = new ArrayList();
            this.f62797j = new ArrayList();
            this.f62802o = d.AUTOMATIC;
            this.f62804q = -1L;
            this.f62806s = new e();
            this.f62807t = new LinkedHashSet();
            this.f62808u = new LinkedHashSet();
            this.f62809v = new ArrayList();
            this.f62810w = true;
            this.E = true;
            this.f62788a = Reflection.d(klass);
            this.f62789b = context;
            this.f62790c = str;
            this.f62791d = null;
        }
    }
}