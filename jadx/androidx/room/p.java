package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.c1;
import androidx.room.u1;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: DatabaseConfiguration.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\b\u0016\u0018\u00002\u00020\u0001Bí\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n\u0012\u0006\u0010&\u001a\u00020\r\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,Bk\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b+\u0010-B\u0083\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010.\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b+\u0010/B\u0097\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010.\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b+\u00100B§\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010.\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\u0004\b+\u00101B±\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010.\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b+\u00102B¿\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010.\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b+\u00103BÍ\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010.\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n¢\u0006\u0004\b+\u00104BÏ\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n¢\u0006\u0004\b+\u00105B×\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n\u0012\u0006\u0010&\u001a\u00020\r¢\u0006\u0004\b+\u00106J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u0019H\u0017¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\r2\u0006\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u0019H\u0016¢\u0006\u0004\b<\u0010=J\u009f\u0002\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n2\b\b\u0002\u0010&\u001a\u00020\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010@R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010IR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010JR\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0013\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010LR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0016\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010IR\u0014\u0010\u0017\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010IR\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bC\u0010TR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010BR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010HR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010HR\u0014\u0010&\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010IR\u0016\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010.\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010IR\"\u0010g\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010I\u001a\u0004\bG\u0010e\"\u0004\bM\u0010fR\"\u0010l\u001a\u00020\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bE\u0010j\"\u0004\bK\u0010k¨\u0006m"}, d2 = {"Landroidx/room/p;", "", "Landroid/content/Context;", "context", "", "name", "Lv3/e$c;", "sqliteOpenHelperFactory", "Landroidx/room/u1$e;", "migrationContainer", "", "Landroidx/room/u1$b;", "callbacks", "", "allowMainThreadQueries", "Landroidx/room/u1$d;", "journalMode", "Ljava/util/concurrent/Executor;", "queryExecutor", "transactionExecutor", "Landroid/content/Intent;", "multiInstanceInvalidationServiceIntent", "requireMigration", "allowDestructiveMigrationOnDowngrade", "", "", "migrationNotRequiredFrom", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "Landroidx/room/u1$f;", "prepackagedDatabaseCallback", "typeConverters", "Landroidx/room/migration/a;", "autoMigrationSpecs", "allowDestructiveMigrationForAllTables", "Lu3/d;", "sqliteDriver", "Lkotlin/coroutines/CoroutineContext;", "queryCoroutineContext", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;Ljava/util/List;Ljava/util/List;ZLu3/d;Lkotlin/coroutines/CoroutineContext;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;ZLjava/util/Set;)V", "multiInstanceInvalidation", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;Ljava/util/List;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;Ljava/util/List;Ljava/util/List;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;Ljava/util/List;Ljava/util/List;)V", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;Ljava/util/List;Ljava/util/List;Z)V", "version", "g", "(I)Z", "fromVersion", "toVersion", "f", "(II)Z", "a", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$c;Landroidx/room/u1$e;Ljava/util/List;ZLandroidx/room/u1$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/u1$f;Ljava/util/List;Ljava/util/List;ZLu3/d;Lkotlin/coroutines/CoroutineContext;)Landroidx/room/p;", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "Lv3/e$c;", "d", "Landroidx/room/u1$e;", "e", "Ljava/util/List;", "Z", "Landroidx/room/u1$d;", "h", "Ljava/util/concurrent/Executor;", "i", "j", "Landroid/content/Intent;", "k", "l", "m", "Ljava/util/Set;", "()Ljava/util/Set;", "n", "o", "Ljava/io/File;", "p", "Ljava/util/concurrent/Callable;", "q", "Landroidx/room/u1$f;", "r", "s", "t", "u", "Lu3/d;", "v", "Lkotlin/coroutines/CoroutineContext;", "w", "x", "()Z", "(Z)V", "useTempTrackingTable", "y", "I", "()I", "(I)V", "preparedStatementCacheSize", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Context f62477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    @JvmField
    public final String f62478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    @JvmField
    public final e.c f62479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public final u1.e f62480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    @JvmField
    public final List<u1.b> f62481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    public final boolean f62482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public final u1.d f62483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Executor f62484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Executor f62485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @JvmField
    public final Intent f62486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @JvmField
    public final boolean f62487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @JvmField
    public final boolean f62488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final Set<Integer> f62489m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    @JvmField
    public final String f62490n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    @JvmField
    public final File f62491o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    @JvmField
    public final Callable<InputStream> f62492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    @JvmField
    public final u1.f f62493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    @JvmField
    public final List<Object> f62494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    @JvmField
    public final List<androidx.room.migration.a> f62495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @JvmField
    public final boolean f62496t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    @JvmField
    public final u3.d f62497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    @JvmField
    public final CoroutineContext f62498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @JvmField
    public final boolean f62499w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f62500x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f62501y;

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"LambdaLast"})
    public p(@qd.l Context context, @qd.m String str, @qd.m e.c cVar, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, @qd.m Intent intent, boolean z11, boolean z12, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar, @qd.l List<? extends Object> typeConverters, @qd.l List<? extends androidx.room.migration.a> autoMigrationSpecs, boolean z13, @qd.m u3.d dVar, @qd.m CoroutineContext coroutineContext) {
        Intrinsics.p(context, "context");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intrinsics.p(typeConverters, "typeConverters");
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
        this.f62477a = context;
        this.f62478b = str;
        this.f62479c = cVar;
        this.f62480d = migrationContainer;
        this.f62481e = list;
        this.f62482f = z10;
        this.f62483g = journalMode;
        this.f62484h = queryExecutor;
        this.f62485i = transactionExecutor;
        this.f62486j = intent;
        this.f62487k = z11;
        this.f62488l = z12;
        this.f62489m = set;
        this.f62490n = str2;
        this.f62491o = file;
        this.f62492p = callable;
        this.f62493q = fVar;
        this.f62494r = typeConverters;
        this.f62495s = autoMigrationSpecs;
        this.f62496t = z13;
        this.f62497u = dVar;
        this.f62498v = coroutineContext;
        this.f62499w = intent != null;
        this.f62500x = true;
        this.f62501y = 25;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ p b(p pVar, Context context, String str, e.c cVar, u1.e eVar, List list, boolean z10, u1.d dVar, Executor executor, Executor executor2, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, u1.f fVar, List list2, List list3, boolean z13, u3.d dVar2, CoroutineContext coroutineContext, int i10, Object obj) {
        CoroutineContext coroutineContext2;
        u3.d dVar3;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i10 & 1) != 0 ? pVar.f62477a : context;
        String str3 = (i10 & 2) != 0 ? pVar.f62478b : str;
        e.c cVar2 = (i10 & 4) != 0 ? pVar.f62479c : cVar;
        u1.e eVar2 = (i10 & 8) != 0 ? pVar.f62480d : eVar;
        List list4 = (i10 & 16) != 0 ? pVar.f62481e : list;
        boolean z14 = (i10 & 32) != 0 ? pVar.f62482f : z10;
        u1.d dVar4 = (i10 & 64) != 0 ? pVar.f62483g : dVar;
        Executor executor3 = (i10 & 128) != 0 ? pVar.f62484h : executor;
        Executor executor4 = (i10 & 256) != 0 ? pVar.f62485i : executor2;
        Intent intent2 = (i10 & 512) != 0 ? pVar.f62486j : intent;
        boolean z15 = (i10 & 1024) != 0 ? pVar.f62487k : z11;
        boolean z16 = (i10 & 2048) != 0 ? pVar.f62488l : z12;
        Set set2 = (i10 & 4096) != 0 ? pVar.f62489m : set;
        String str4 = (i10 & 8192) != 0 ? pVar.f62490n : str2;
        Context context3 = context2;
        File file2 = (i10 & 16384) != 0 ? pVar.f62491o : file;
        Callable callable2 = (i10 & 32768) != 0 ? pVar.f62492p : callable;
        u1.f fVar2 = (i10 & 65536) != 0 ? pVar.f62493q : fVar;
        List list5 = (i10 & 131072) != 0 ? pVar.f62494r : list2;
        List list6 = (i10 & 262144) != 0 ? pVar.f62495s : list3;
        boolean z17 = (i10 & 524288) != 0 ? pVar.f62496t : z13;
        u3.d dVar5 = (i10 & 1048576) != 0 ? pVar.f62497u : dVar2;
        if ((i10 & 2097152) != 0) {
            dVar3 = dVar5;
            coroutineContext2 = pVar.f62498v;
        } else {
            coroutineContext2 = coroutineContext;
            dVar3 = dVar5;
        }
        return pVar.a(context3, str3, cVar2, eVar2, list4, z14, dVar4, executor3, executor4, intent2, z15, z16, set2, str4, file2, callable2, fVar2, list5, list6, z17, dVar3, coroutineContext2);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final p a(@qd.l Context context, @qd.m String str, @qd.m e.c cVar, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, @qd.m Intent intent, boolean z11, boolean z12, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar, @qd.l List<? extends Object> typeConverters, @qd.l List<? extends androidx.room.migration.a> autoMigrationSpecs, boolean z13, @qd.m u3.d dVar, @qd.m CoroutineContext coroutineContext) {
        Intrinsics.p(context, "context");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intrinsics.p(typeConverters, "typeConverters");
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
        p pVar = new p(context, str, cVar, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z11, z12, set, str2, file, callable, fVar, typeConverters, autoMigrationSpecs, z13, dVar, coroutineContext);
        pVar.f62500x = this.f62500x;
        pVar.f62501y = this.f62501y;
        return pVar;
    }

    @qd.m
    public final Set<Integer> c() {
        return this.f62489m;
    }

    public final int d() {
        return this.f62501y;
    }

    public final boolean e() {
        return this.f62500x;
    }

    public boolean f(int i10, int i11) {
        return androidx.room.util.l.d(this, i10, i11);
    }

    @Deprecated(message = "Use [isMigrationRequired(int, int)] which takes\n      [allowDestructiveMigrationOnDowngrade] into account.", replaceWith = @ReplaceWith(expression = "isMigrationRequired(version, version + 1)", imports = {}))
    public boolean g(int i10) {
        return f(i10, i10 + 1);
    }

    public final void h(int i10) {
        this.f62501y = i10;
    }

    public final void i(boolean z10) {
        this.f62500x = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, boolean z11, @qd.m Set<Integer> set) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        EmptyList emptyList = EmptyList.f107855a;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, queryExecutor, null, z11, false, set, null, null, null, null, emptyList, emptyList, false, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, boolean z11, boolean z12, boolean z13, @qd.m Set<Integer> set) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        EmptyList emptyList = EmptyList.f107855a;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, null, null, null, null, emptyList, emptyList, false, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, boolean z11, boolean z12, boolean z13, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        EmptyList emptyList = EmptyList.f107855a;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, null, null, emptyList, emptyList, false, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, boolean z11, boolean z12, boolean z13, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        EmptyList emptyList = EmptyList.f107855a;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, null, emptyList, emptyList, false, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"LambdaLast"})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, boolean z11, boolean z12, boolean z13, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar) {
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intent intent = z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null;
        EmptyList emptyList = EmptyList.f107855a;
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, fVar, emptyList, emptyList, false, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"LambdaLast"})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, boolean z11, boolean z12, boolean z13, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar, @qd.l List<? extends Object> typeConverters) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z12, z13, set, str2, file, callable, fVar, typeConverters, EmptyList.f107855a, false, null, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intrinsics.p(typeConverters, "typeConverters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"LambdaLast"})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, boolean z11, boolean z12, boolean z13, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar, @qd.l List<? extends Object> typeConverters, @qd.l List<? extends androidx.room.migration.a> autoMigrationSpecs) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, z11 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z12, z13, set, str2, file, callable, null, typeConverters, autoMigrationSpecs, false, null, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intrinsics.p(typeConverters, "typeConverters");
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"LambdaLast"})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, @qd.m Intent intent, boolean z11, boolean z12, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar, @qd.l List<? extends Object> typeConverters, @qd.l List<? extends androidx.room.migration.a> autoMigrationSpecs) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z11, z12, set, str2, file, callable, null, typeConverters, autoMigrationSpecs, false, null, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intrinsics.p(typeConverters, "typeConverters");
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public p(@qd.l Context context, @qd.m String str, @qd.l e.c sqliteOpenHelperFactory, @qd.l u1.e migrationContainer, @qd.m List<? extends u1.b> list, boolean z10, @qd.l u1.d journalMode, @qd.l Executor queryExecutor, @qd.l Executor transactionExecutor, @qd.m Intent intent, boolean z11, boolean z12, @qd.m Set<Integer> set, @qd.m String str2, @qd.m File file, @qd.m Callable<InputStream> callable, @qd.m u1.f fVar, @qd.l List<? extends Object> typeConverters, @qd.l List<? extends androidx.room.migration.a> autoMigrationSpecs, boolean z13) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z10, journalMode, queryExecutor, transactionExecutor, intent, z11, z12, set, str2, file, callable, null, typeConverters, autoMigrationSpecs, z13, null, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.p(migrationContainer, "migrationContainer");
        Intrinsics.p(journalMode, "journalMode");
        Intrinsics.p(queryExecutor, "queryExecutor");
        Intrinsics.p(transactionExecutor, "transactionExecutor");
        Intrinsics.p(typeConverters, "typeConverters");
        Intrinsics.p(autoMigrationSpecs, "autoMigrationSpecs");
    }
}