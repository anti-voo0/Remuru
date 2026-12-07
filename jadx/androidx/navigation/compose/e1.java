package androidx.navigation.compose;

import androidx.collection.w2;
import androidx.compose.animation.core.a4;
import androidx.compose.animation.core.l2;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.y3;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.lifecycle.o2;
import androidx.navigation.a2;
import androidx.navigation.compose.d;
import androidx.navigation.compose.e;
import androidx.navigation.compose.e1;
import androidx.navigation.g2;
import androidx.navigation.g3;
import androidx.navigation.i2;
import androidx.navigation.t2;
import androidx.navigation.t3;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aN\u0010\f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aÜ\u0001\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u001f\b\u0002\u0010\u0013\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\n2\u001f\b\u0002\u0010\u0015\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\n2\u001f\b\u0002\u0010\u0016\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\n2\u001f\b\u0002\u0010\u0017\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u009a\u0002\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022$\b\u0002\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0016\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0017\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2(\b\u0002\u0010\u001c\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aÁ\u0002\u0010$\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u001f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u001d\b\u0002\u0010#\u001a\u0017\u0012\u0004\u0012\u00020!\u0012\r\u0012\u000b\u0012\u0002\b\u00030\"¢\u0006\u0002\b\u001a0 2$\b\u0002\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0016\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0017\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2(\b\u0002\u0010\u001c\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b$\u0010%\u001a½\u0002\u0010'\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020&2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001f2\u001d\b\u0002\u0010#\u001a\u0017\u0012\u0004\u0012\u00020!\u0012\r\u0012\u000b\u0012\u0002\b\u00030\"¢\u0006\u0002\b\u001a0 2$\b\u0002\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0016\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0017\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2(\b\u0002\u0010\u001c\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b'\u0010(\u001a)\u0010+\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b+\u0010,\u001a·\u0001\u0010-\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001f\b\u0002\u0010\u0013\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\n2\u001f\b\u0002\u0010\u0015\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\n2\u001f\b\u0002\u0010\u0016\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\n2\u001f\b\u0002\u0010\u0017\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b-\u0010.\u001aõ\u0001\u0010/\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2$\b\u0002\u0010\u0013\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0016\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2$\b\u0002\u0010\u0017\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\n2(\b\u0002\u0010\u001c\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0007¢\u0006\u0002\b\u001a¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b/\u00100\u001a#\u00103\u001a\u0004\u0018\u00010\u0012*\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b3\u00104\u001a#\u00105\u001a\u0004\u0018\u00010\u0014*\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b5\u00106\u001a#\u00107\u001a\u0004\u0018\u00010\u0012*\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b7\u00104\u001a#\u00108\u001a\u0004\u0018\u00010\u0014*\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b8\u00106\u001a#\u00109\u001a\u0004\u0018\u00010\u001b*\u0002012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b9\u0010:¨\u0006C²\u0006\u0012\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00110;8\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010@\u001a\u00020?8\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00110;8\nX\u008a\u0084\u0002²\u0006\u0012\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00110;8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/navigation/t2;", "navController", "", "startDestination", "Landroidx/compose/ui/g0;", "modifier", "route", "Lkotlin/Function1;", "Landroidx/navigation/i2;", "", "Lkotlin/ExtensionFunctionType;", "builder", "K", "(Landroidx/navigation/t2;Ljava/lang/String;Landroidx/compose/ui/g0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/e;", "contentAlignment", "Landroidx/compose/animation/m;", "Landroidx/navigation/p0;", "Landroidx/compose/animation/n0;", "enterTransition", "Landroidx/compose/animation/p0;", "exitTransition", "popEnterTransition", "popExitTransition", "I", "(Landroidx/navigation/t2;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Lkotlin/jvm/JvmSuppressWildcards;", "Landroidx/compose/animation/l2;", "sizeTransform", "J", "(Landroidx/navigation/t2;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "typeMap", "L", "(Landroidx/navigation/t2;Lkotlin/reflect/KClass;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "", "H", "(Landroidx/navigation/t2;Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "Landroidx/navigation/g2;", "graph", "E", "(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "F", "(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "G", "(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/navigation/a2;", "scope", "D0", "(Landroidx/navigation/a2;Landroidx/compose/animation/m;)Landroidx/compose/animation/n0;", "E0", "(Landroidx/navigation/a2;Landroidx/compose/animation/m;)Landroidx/compose/animation/p0;", "F0", "G0", "H0", "(Landroidx/navigation/a2;Landroidx/compose/animation/m;)Landroidx/compose/animation/l2;", "", "currentBackStack", "", "progress", "", "inPredictiveBack", "allVisibleEntries", "visibleEntries", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 NavController.kt\nandroidx/navigation/NavControllerKt__NavControllerKt\n+ 4 NavGraphBuilder.kt\nandroidx/navigation/NavGraphBuilderKt__NavGraphBuilderKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 NavigatorProvider.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProviderKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n*L\n1#1,786:1\n1225#2,3:787\n1228#2,3:792\n1225#2,6:795\n1225#2,6:801\n1225#2,3:807\n1228#2,3:812\n1225#2,6:815\n1225#2,6:821\n1225#2,3:827\n1228#2,3:832\n1225#2,6:835\n1225#2,6:841\n1225#2,3:847\n1228#2,3:852\n1225#2,6:855\n1225#2,6:861\n1225#2,3:867\n1228#2,3:872\n1225#2,6:875\n1225#2,6:881\n1225#2,6:887\n1225#2,6:893\n1225#2,6:901\n1225#2,6:907\n1225#2,6:913\n1225#2,6:919\n1225#2,6:925\n1225#2,6:931\n1225#2,6:937\n1225#2,6:943\n1225#2,6:949\n1225#2,6:955\n1225#2,6:961\n1225#2,6:967\n1225#2,6:973\n1225#2,6:979\n1225#2,6:985\n1225#2,6:991\n658#3:790\n658#3:810\n658#3:830\n675#3:850\n692#3:870\n40#4:791\n40#4:811\n40#4:831\n58#4:851\n76#4:871\n77#5:899\n84#6:900\n84#6:997\n81#7:998\n81#7:1002\n107#7,2:1003\n81#7:1010\n81#7:1014\n79#8:999\n112#8,2:1000\n64#9,5:1005\n64#9,5:1015\n774#10:1011\n865#10,2:1012\n744#11,7:1020\n*S KotlinDebug\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt\n*L\n94#1:787,3\n94#1:792,3\n132#1:795,6\n135#1:801,6\n146#1:807,3\n146#1:812,3\n189#1:815,6\n195#1:821,6\n214#1:827,3\n214#1:832,3\n261#1:835,6\n267#1:841,6\n286#1:847,3\n286#1:852,3\n333#1:855,6\n339#1:861,6\n358#1:867,3\n358#1:872,3\n420#1:875,6\n423#1:881,6\n468#1:887,6\n474#1:893,6\n510#1:901,6\n511#1:907,6\n512#1:913,6\n546#1:919,6\n557#1:925,6\n567#1:931,6\n570#1:937,6\n584#1:943,6\n600#1:949,6\n608#1:955,6\n614#1:961,6\n624#1:967,6\n632#1:973,6\n665#1:979,6\n690#1:985,6\n718#1:991,6\n95#1:790\n147#1:810\n215#1:830\n287#1:850\n359#1:870\n95#1:791\n147#1:811\n215#1:831\n287#1:851\n359#1:871\n491#1:899\n505#1:900\n735#1:997\n508#1:998\n511#1:1002\n511#1:1003,2\n554#1:1010\n557#1:1014\n510#1:999\n510#1:1000,2\n549#1:1005,5\n609#1:1015,5\n559#1:1011\n559#1:1012,2\n670#1:1020,7\n*E\n"})
public final class e1 {

    /* JADX INFO: compiled from: NavHost.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "Landroidx/navigation/compose/internal/BackEventCompat;", "backEvent", "", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigation.compose.NavHostKt$NavHost$25$1", f = "NavHost.kt", i = {1}, l = {524, 534}, m = "invokeSuspend", n = {"currentBackStackEntry"}, s = {"L$0"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.flow.i<? extends androidx.activity.m>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f58752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.compose.e f58753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<List<androidx.navigation.p0>> f58754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b5 f58755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f58756f;

        /* JADX INFO: renamed from: androidx.navigation.compose.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0483a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0483a<T> f58757a = new C0483a<>();

            C0483a() {
            }

            public final Object a(androidx.activity.m mVar, Continuation<? super Unit> continuation) {
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public Object emit(Object obj, Continuation continuation) {
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: NavHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e5<Boolean> f58758a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b5 f58759b;

            b(e5<Boolean> e5Var, b5 b5Var) {
                this.f58758a = e5Var;
                this.f58759b = b5Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.activity.m mVar, Continuation<? super Unit> continuation) {
                e1.h0(this.f58758a, true);
                this.f58759b.A(mVar.b());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.navigation.compose.e eVar, d9<? extends List<androidx.navigation.p0>> d9Var, b5 b5Var, e5<Boolean> e5Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f58753c = eVar;
            this.f58754d = d9Var;
            this.f58755e = b5Var;
            this.f58756f = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f58753c, this.f58754d, this.f58755e, this.f58756f, continuation);
            aVar.f58752b = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.navigation.p0 p0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f58751a;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p0Var = (androidx.navigation.p0) this.f58752b;
                    ResultKt.n(obj);
                    this.f58753c.o(p0Var, false);
                    e1.h0(this.f58756f, false);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVar = (kotlinx.coroutines.flow.i) this.f58752b;
                if (((List) this.f58754d.getValue()).size() < 2) {
                    kotlinx.coroutines.flow.j jVar = C0483a.f58757a;
                    this.f58751a = 1;
                } else {
                    this.f58755e.A(0.0f);
                    androidx.navigation.p0 p0Var2 = (androidx.navigation.p0) CollectionsKt.u3((List) this.f58754d.getValue());
                    this.f58753c.v(p0Var2);
                    this.f58753c.v((androidx.navigation.p0) ((List) this.f58754d.getValue()).get(((List) this.f58754d.getValue()).size() - 2));
                    b bVar = new b(this.f58756f, this.f58755e);
                    this.f58752b = p0Var2;
                    this.f58751a = 2;
                    if (iVar.collect(bVar, this) != coroutineSingletons) {
                        p0Var = p0Var2;
                        this.f58753c.o(p0Var, false);
                        e1.h0(this.f58756f, false);
                        return Unit.f107790a;
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                e1.h0(this.f58756f, false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.i<androidx.activity.m> iVar, Continuation<? super Unit> continuation) {
            return ((a) create(iVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigation.compose.NavHostKt$NavHost$28$1", f = "NavHost.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l2<androidx.navigation.p0> f58761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<List<androidx.navigation.p0>> f58762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b5 f58763d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(l2<androidx.navigation.p0> l2Var, d9<? extends List<androidx.navigation.p0>> d9Var, b5 b5Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f58761b = l2Var;
            this.f58762c = d9Var;
            this.f58763d = b5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f58761b, this.f58762c, this.f58763d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f58760a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (((List) this.f58762c.getValue()).size() > 1) {
                    androidx.navigation.p0 p0Var = (androidx.navigation.p0) ((List) this.f58762c.getValue()).get(((List) this.f58762c.getValue()).size() - 2);
                    l2<androidx.navigation.p0> l2Var = this.f58761b;
                    float fD = this.f58763d.d();
                    this.f58760a = 1;
                    if (l2Var.U(fD, p0Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigation.compose.NavHostKt$NavHost$29$1", f = "NavHost.kt", i = {}, l = {636, 643}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f58765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l2<androidx.navigation.p0> f58766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.p0 f58767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n3<androidx.navigation.p0> f58768e;

        /* JADX INFO: compiled from: NavHost.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.navigation.compose.NavHostKt$NavHost$29$1$1$1", f = "NavHost.kt", i = {}, l = {651, 655}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f58769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f58770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l2<androidx.navigation.p0> f58771c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.navigation.p0 f58772d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(float f10, l2<androidx.navigation.p0> l2Var, androidx.navigation.p0 p0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f58770b = f10;
                this.f58771c = l2Var;
                this.f58772d = p0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f58770b, this.f58771c, this.f58772d, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
            
                if (r11.c0(r1, r10) == r0) goto L20;
             */
            /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f58769a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    float f10 = this.f58770b;
                    if (f10 > 0.0f) {
                        l2<androidx.navigation.p0> l2Var = this.f58771c;
                        this.f58769a = 1;
                        aVar = this;
                        if (l2.V(l2Var, f10, null, aVar, 2, null) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (aVar.f58770b == 0.0f) {
                        l2<androidx.navigation.p0> l2Var2 = aVar.f58771c;
                        androidx.navigation.p0 p0Var = aVar.f58772d;
                        aVar.f58769a = 2;
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
                aVar = this;
                if (aVar.f58770b == 0.0f) {
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l2<androidx.navigation.p0> l2Var, androidx.navigation.p0 p0Var, n3<androidx.navigation.p0> n3Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f58766c = l2Var;
            this.f58767d = p0Var;
            this.f58768e = n3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(kotlinx.coroutines.r0 r0Var, l2 l2Var, androidx.navigation.p0 p0Var, float f10, float f11) {
            kotlinx.coroutines.k.f(r0Var, null, null, new a(f10, l2Var, p0Var, null), 3, null);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f58766c, this.f58767d, this.f58768e, continuation);
            cVar.f58765b = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            if (androidx.compose.animation.core.l2.E(r4, r5, null, r10, 2, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x007b, code lost:
        
            if (androidx.compose.animation.core.h3.o(r1, 0.0f, 0.0f, r4, r5, r10, 4, null) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f58764a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f58765b;
                if (Intrinsics.g(this.f58766c.a(), this.f58767d)) {
                    long jZ = this.f58768e.z() / ((long) 1000000);
                    float fL = this.f58766c.L();
                    a4 a4VarT = androidx.compose.animation.core.o.t((int) (this.f58766c.L() * jZ), 0, null, 6, null);
                    final l2<androidx.navigation.p0> l2Var = this.f58766c;
                    final androidx.navigation.p0 p0Var = this.f58767d;
                    Function2 function2 = new Function2() { // from class: androidx.navigation.compose.f1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return e1.c.n(r0Var, l2Var, p0Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f58764a = 2;
                } else {
                    l2<androidx.navigation.p0> l2Var2 = this.f58766c;
                    androidx.navigation.p0 p0Var2 = this.f58767d;
                    this.f58764a = 1;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$32\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,786:1\n543#2,6:787\n*S KotlinDebug\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$32\n*L\n706#1:787,6\n*E\n"})
    static final class d implements Function4<androidx.compose.animation.k, androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l2<androidx.navigation.p0> f58773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.p0 f58774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.saveable.n f58775c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f58776d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d9<List<androidx.navigation.p0>> f58777e;

        /* JADX INFO: compiled from: NavHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.navigation.p0 f58778a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.k f58779b;

            a(androidx.navigation.p0 p0Var, androidx.compose.animation.k kVar) {
                this.f58778a = p0Var;
                this.f58779b = kVar;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if ((i10 & 3) == 2 && h0Var.n()) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1263531443, i10, -1, "androidx.navigation.compose.NavHost.<anonymous>.<anonymous> (NavHost.kt:711)");
                }
                a2 a2VarF = this.f58778a.f();
                Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                ((e.b) a2VarF).v0().H(this.f58779b, this.f58778a, h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(l2<androidx.navigation.p0> l2Var, androidx.navigation.p0 p0Var, androidx.compose.runtime.saveable.n nVar, e5<Boolean> e5Var, d9<? extends List<androidx.navigation.p0>> d9Var) {
            this.f58773a = l2Var;
            this.f58774b = p0Var;
            this.f58775c = nVar;
            this.f58776d = e5Var;
            this.f58777e = d9Var;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(kVar, p0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.animation.k kVar, androidx.navigation.p0 p0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            Object objPrevious;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(820763100, i10, -1, "androidx.navigation.compose.NavHost.<anonymous> (NavHost.kt:697)");
            }
            boolean zG = Intrinsics.g(this.f58773a.a(), this.f58774b);
            if (!e1.g0(this.f58776d) && !zG) {
                List list = (List) this.f58777e.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIterator.previous();
                        if (Intrinsics.g(p0Var, (androidx.navigation.p0) objPrevious)) {
                            break;
                        }
                    }
                }
                p0Var = (androidx.navigation.p0) objPrevious;
            }
            if (p0Var == null) {
                h0Var.N(105930796);
            } else {
                h0Var.N(-1520603531);
                s.d(p0Var, this.f58775c, androidx.compose.runtime.internal.a0.e(-1263531443, true, new a(p0Var, kVar), h0Var, 54), h0Var, 384);
            }
            h0Var.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: NavHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigation.compose.NavHostKt$NavHost$33$1", f = "NavHost.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$33$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n+ 4 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,786:1\n1863#2,2:787\n844#3:789\n846#3,4:803\n850#3:813\n374#4,6:790\n384#4,3:797\n387#4,2:801\n390#4,6:807\n1956#5:796\n1820#5:800\n*S KotlinDebug\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$33$1\n*L\n728#1:787,2\n729#1:789\n729#1:803,4\n729#1:813\n729#1:790,6\n729#1:797,3\n729#1:801,2\n729#1:807,6\n729#1:796\n729#1:800\n*E\n"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<androidx.navigation.p0> f58781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t2 f58782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.p0 f58783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.collection.l2<String> f58784e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d9<List<androidx.navigation.p0>> f58785f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.compose.e f58786g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(n3<androidx.navigation.p0> n3Var, t2 t2Var, androidx.navigation.p0 p0Var, androidx.collection.l2<String> l2Var, d9<? extends List<androidx.navigation.p0>> d9Var, androidx.navigation.compose.e eVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f58781b = n3Var;
            this.f58782c = t2Var;
            this.f58783d = p0Var;
            this.f58784e = l2Var;
            this.f58785f = d9Var;
            this.f58786g = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f58781b, this.f58782c, this.f58783d, this.f58784e, this.f58785f, this.f58786g, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f58780a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (Intrinsics.g(this.f58781b.p(), this.f58781b.y()) && (this.f58782c.H() == null || Intrinsics.g(this.f58781b.y(), this.f58783d))) {
                List list = (List) this.f58785f.getValue();
                androidx.navigation.compose.e eVar = this.f58786g;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    eVar.u((androidx.navigation.p0) it.next());
                }
                androidx.collection.l2<String> l2Var = this.f58784e;
                n3<androidx.navigation.p0> n3Var = this.f58781b;
                long[] jArr = l2Var.f6264a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    int i13 = (i10 << 3) + i12;
                                    Object obj2 = l2Var.f6265b[i13];
                                    float f10 = l2Var.f6266c[i13];
                                    if (!Intrinsics.g((String) obj2, ((androidx.navigation.p0) n3Var.y()).h())) {
                                        l2Var.j0(i13);
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 NavHost.kt\nandroidx/navigation/compose/NavHostKt\n*L\n1#1,490:1\n549#2:491\n*E\n"})
    public static final class f implements r1 {
        @Override // androidx.compose.runtime.r1
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 NavHost.kt\nandroidx/navigation/compose/NavHostKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,490:1\n610#2:491\n611#2:494\n1863#3,2:492\n*S KotlinDebug\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt\n*L\n610#1:492,2\n*E\n"})
    public static final class g implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9 f58787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.compose.e f58788b;

        public g(d9 d9Var, androidx.navigation.compose.e eVar) {
            this.f58787a = d9Var;
            this.f58788b = eVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            Iterator it = ((List) this.f58787a.getValue()).iterator();
            while (it.hasNext()) {
                this.f58788b.u((androidx.navigation.p0) it.next());
            }
        }
    }

    public static final List C0(d9 d9Var) {
        return (List) d9Var.getValue();
    }

    private static final androidx.compose.animation.n0 D0(a2 a2Var, androidx.compose.animation.m<androidx.navigation.p0> mVar) {
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1I1;
        if (a2Var instanceof e.b) {
            Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1W0 = ((e.b) a2Var).w0();
            if (function1W0 != null) {
                return function1W0.invoke(mVar);
            }
            return null;
        }
        if (!(a2Var instanceof d.a) || (function1I1 = ((d.a) a2Var).i1()) == null) {
            return null;
        }
        return function1I1.invoke(mVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of NavHost that supports AnimatedContent")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void E(final t2 t2Var, final g2 g2Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        t2 t2Var2;
        int i12;
        g2 g2Var2;
        androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.g0 g0Var3;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-957014592);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            t2Var2 = t2Var;
        } else if ((i10 & 6) == 0) {
            t2Var2 = t2Var;
            i12 = (h0VarA0.t0(t2Var2) ? 4 : 2) | i10;
        } else {
            t2Var2 = t2Var;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            g2Var2 = g2Var;
        } else {
            g2Var2 = g2Var;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(g2Var2) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i12 & org.objectweb.asm.w.H2) == 146 || !h0VarA0.n()) {
                androidx.compose.ui.g0 g0Var4 = i13 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-957014592, i12, -1, "androidx.navigation.compose.NavHost (NavHost.kt:392)");
                }
                G(t2Var2, g2Var2, g0Var4, null, null, null, null, null, null, h0VarA0, i12 & 1022, 504);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
            } else {
                h0VarA0.E();
                g0Var3 = g0Var2;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.r0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return e1.V(t2Var, g2Var, g0Var3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 384;
        g0Var2 = g0Var;
        if ((i12 & org.objectweb.asm.w.H2) == 146) {
            if (i13 == 0) {
            }
            if (androidx.compose.runtime.j0.G()) {
            }
            G(t2Var2, g2Var2, g0Var4, null, null, null, null, null, null, h0VarA0, i12 & 1022, 504);
            if (androidx.compose.runtime.j0.G()) {
            }
            g0Var3 = g0Var4;
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final androidx.compose.animation.p0 E0(a2 a2Var, androidx.compose.animation.m<androidx.navigation.p0> mVar) {
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1J1;
        if (a2Var instanceof e.b) {
            Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1X0 = ((e.b) a2Var).x0();
            if (function1X0 != null) {
                return function1X0.invoke(mVar);
            }
            return null;
        }
        if (!(a2Var instanceof d.a) || (function1J1 = ((d.a) a2Var).j1()) == null) {
            return null;
        }
        return function1J1.invoke(mVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of NavHost that supports sizeTransform")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void F(final t2 t2Var, final g2 g2Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, Function1 function1, Function1 function12, Function1 function13, Function1 function14, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        t2 t2Var2;
        int i12;
        g2 g2Var2;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.ui.e eVarC;
        int i14;
        Function1 function15;
        int i15;
        Function1 function16;
        Function1 function17;
        int i16;
        Function1 function18;
        androidx.compose.ui.g0 g0Var3;
        int i17;
        Function1 function19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var4;
        final androidx.compose.ui.e eVar2;
        final Function1 function110;
        final Function1 function111;
        final Function1 function112;
        final Function1 function113;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1818191915);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            t2Var2 = t2Var;
        } else {
            t2Var2 = t2Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(t2Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            g2Var2 = g2Var;
        } else {
            g2Var2 = g2Var;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(g2Var2) ? 32 : 16;
            }
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= 384;
        } else {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    eVarC = eVar;
                    i12 |= h0VarA0.M(eVarC) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function15 = function1;
                        i12 |= h0VarA0.t0(function15) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            function16 = function12;
                            i12 |= h0VarA0.t0(function16) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                function17 = function13;
                                int i19 = h0VarA0.t0(function17) ? 1048576 : 524288;
                                i12 |= i19;
                            } else {
                                function17 = function13;
                            }
                            i12 |= i19;
                        } else {
                            function17 = function13;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.t0(function14)) ? 8388608 : 4194304;
                        }
                        int i20 = i12;
                        if ((i12 & 4793491) == 4793490 && h0VarA0.n()) {
                            h0VarA0.E();
                            h0Var2 = h0VarA0;
                            g0Var4 = g0Var2;
                            eVar2 = eVarC;
                            function110 = function15;
                            function111 = function16;
                            function112 = function17;
                            function113 = function14;
                        } else {
                            h0VarA0.u0();
                            if ((i10 & 1) != 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i18 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    eVarC = androidx.compose.ui.e.f31990a.C();
                                }
                                if (i14 != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new k0();
                                        h0VarA0.h0(objR0);
                                    }
                                    function15 = (Function1) objR0;
                                }
                                if (i15 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new m0();
                                        h0VarA0.h0(objR02);
                                    }
                                    function16 = (Function1) objR02;
                                }
                                if ((i11 & 64) == 0) {
                                    i16 = i20 & (-3670017);
                                    function17 = function15;
                                } else {
                                    i16 = i20;
                                }
                                if ((i11 & 128) == 0) {
                                    g0Var3 = g0Var5;
                                    i17 = (-29360129) & i16;
                                    function19 = function16;
                                    function18 = function19;
                                    Function1 function114 = function17;
                                    androidx.compose.ui.e eVar3 = eVarC;
                                    Function1 function115 = function15;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1818191915, i17, -1, "androidx.navigation.compose.NavHost (NavHost.kt:429)");
                                    }
                                    h0Var2 = h0VarA0;
                                    G(t2Var2, g2Var2, g0Var3, eVar3, function115, function19, function114, function18, null, h0Var2, i17 & 33554430, 256);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var4 = g0Var3;
                                    eVar2 = eVar3;
                                    function110 = function115;
                                    function111 = function19;
                                    function112 = function114;
                                    function113 = function18;
                                } else {
                                    function18 = function14;
                                    g0Var3 = g0Var5;
                                    i17 = i16;
                                }
                            } else {
                                h0VarA0.E();
                                i17 = (i11 & 64) != 0 ? i20 & (-3670017) : i20;
                                if ((i11 & 128) != 0) {
                                    i17 &= -29360129;
                                }
                                function18 = function14;
                                g0Var3 = g0Var2;
                            }
                            function19 = function16;
                            Function1 function1142 = function17;
                            androidx.compose.ui.e eVar32 = eVarC;
                            Function1 function1152 = function15;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0Var2 = h0VarA0;
                            G(t2Var2, g2Var2, g0Var3, eVar32, function1152, function19, function1142, function18, null, h0Var2, i17 & 33554430, 256);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var4 = g0Var3;
                            eVar2 = eVar32;
                            function110 = function1152;
                            function111 = function19;
                            function112 = function1142;
                            function113 = function18;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.n0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return e1.Z(t2Var, g2Var, g0Var4, eVar2, function110, function111, function112, function113, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    function16 = function12;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    int i202 = i12;
                    if ((i12 & 4793491) == 4793490) {
                        h0VarA0.u0();
                        if ((i10 & 1) != 0) {
                            if (i18 == 0) {
                            }
                            if (i13 != 0) {
                            }
                            if (i14 != 0) {
                            }
                            if (i15 != 0) {
                            }
                            if ((i11 & 64) == 0) {
                            }
                            if ((i11 & 128) == 0) {
                            }
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function15 = function1;
                i15 = i11 & 32;
                if (i15 != 0) {
                }
                function16 = function12;
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                int i2022 = i12;
                if ((i12 & 4793491) == 4793490) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            eVarC = eVar;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function15 = function1;
            i15 = i11 & 32;
            if (i15 != 0) {
            }
            function16 = function12;
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            int i20222 = i12;
            if ((i12 & 4793491) == 4793490) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        eVarC = eVar;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function15 = function1;
        i15 = i11 & 32;
        if (i15 != 0) {
        }
        function16 = function12;
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        int i202222 = i12;
        if ((i12 & 4793491) == 4793490) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final androidx.compose.animation.n0 F0(a2 a2Var, androidx.compose.animation.m<androidx.navigation.p0> mVar) {
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1K1;
        if (a2Var instanceof e.b) {
            Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1Y0 = ((e.b) a2Var).y0();
            if (function1Y0 != null) {
                return function1Y0.invoke(mVar);
            }
            return null;
        }
        if (!(a2Var instanceof d.a) || (function1K1 = ((d.a) a2Var).k1()) == null) {
            return null;
        }
        return function1K1.invoke(mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(@qd.l final t2 t2Var, @qd.l final g2 g2Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function15, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        androidx.compose.ui.e eVar2;
        int i15;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function16;
        int i16;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function17;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function18;
        int i17;
        int i18;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function19;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function110;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function111;
        final androidx.compose.ui.e eVar3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function112;
        final androidx.compose.ui.g0 g0Var3;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function113;
        CoroutineContext coroutineContext;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function114;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function115;
        int i19;
        o2 o2VarC;
        androidx.compose.ui.g0 g0Var4;
        final e5 e5Var;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function116;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function117;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function118;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function119;
        final androidx.compose.ui.g0 g0Var5;
        final androidx.compose.ui.e eVar4;
        int i20;
        n nVar;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function120;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function121;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function122;
        androidx.compose.runtime.h0 h0Var2;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function123;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function124;
        n nVar2;
        int i21;
        e5 e5Var2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1964664536);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(t2Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(g2Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 384;
            } else {
                if ((i10 & 384) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        eVar2 = eVar;
                        i12 |= h0VarA0.M(eVar2) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            function16 = function1;
                            i12 |= h0VarA0.t0(function16) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                            function17 = function12;
                        } else {
                            function17 = function12;
                            if ((i10 & n.c.f61245m) == 0) {
                                i12 |= h0VarA0.t0(function17) ? 131072 : 65536;
                            }
                        }
                        if ((i10 & 1572864) == 0) {
                            function18 = function13;
                            i12 |= ((i11 & 64) == 0 && h0VarA0.t0(function18)) ? 1048576 : 524288;
                        } else {
                            function18 = function13;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.t0(function14)) ? 8388608 : 4194304;
                        }
                        i17 = i11 & 256;
                        if (i17 != 0) {
                            i12 |= 100663296;
                        } else if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function15) ? 67108864 : 33554432;
                        }
                        i18 = i12;
                        if ((i12 & 38347923) == 38347922 && h0VarA0.n()) {
                            h0VarA0.E();
                            function120 = function14;
                            h0Var2 = h0VarA0;
                            eVar4 = eVar2;
                            function121 = function16;
                            function124 = function15;
                            function123 = function18;
                            g0Var5 = g0Var2;
                            function122 = function17;
                        } else {
                            h0VarA0.u0();
                            if ((i10 & 1) != 0 || h0VarA0.H()) {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                androidx.compose.ui.e eVarC = i14 == 0 ? androidx.compose.ui.e.f31990a.C() : eVar;
                                if (i15 == 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new a0();
                                        h0VarA0.h0(objR0);
                                    }
                                    function19 = (Function1) objR0;
                                } else {
                                    function19 = function16;
                                }
                                if (i16 == 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new y0();
                                        h0VarA0.h0(objR02);
                                    }
                                    function110 = (Function1) objR02;
                                } else {
                                    function110 = function17;
                                }
                                if ((i11 & 64) != 0) {
                                    i18 &= -3670017;
                                    function18 = function19;
                                }
                                if ((i11 & 128) == 0) {
                                    i18 &= -29360129;
                                    function111 = function110;
                                } else {
                                    function111 = function14;
                                }
                                eVar3 = eVarC;
                                function112 = function18;
                                g0Var3 = g0Var2;
                                function113 = function110;
                                coroutineContext = null;
                                function114 = i17 == 0 ? function15 : null;
                                function115 = function111;
                                i19 = i18;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 64) != 0) {
                                    i18 &= -3670017;
                                }
                                if ((i11 & 128) != 0) {
                                    i18 &= -29360129;
                                }
                                eVar3 = eVar;
                                function115 = function14;
                                function112 = function18;
                                g0Var3 = g0Var2;
                                coroutineContext = null;
                                function113 = function17;
                                function19 = function16;
                                i19 = i18;
                                function114 = function15;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1964664536, i19, -1, "androidx.navigation.compose.NavHost (NavHost.kt:488)");
                            }
                            final androidx.lifecycle.o0 o0Var = (androidx.lifecycle.o0) h0VarA0.f0(androidx.lifecycle.compose.d0.c());
                            o2VarC = androidx.lifecycle.viewmodel.compose.b.f46991a.c(h0VarA0, androidx.lifecycle.viewmodel.compose.b.f46993c);
                            if (o2VarC != null) {
                                throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner");
                            }
                            t2Var.c1(o2VarC.getViewModelStore());
                            t2Var.X0(g2Var);
                            t3 t3VarF = t2Var.P().f("composable");
                            final androidx.navigation.compose.e eVar5 = t3VarF instanceof androidx.navigation.compose.e ? (androidx.navigation.compose.e) t3VarF : coroutineContext;
                            if (eVar5 == 0) {
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                o7 o7VarC02 = h0VarA0.c0();
                                if (o7VarC02 != null) {
                                    final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function125 = function112;
                                    ((m6) o7VarC02).a(new Function2() { // from class: androidx.navigation.compose.z0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return e1.c0(t2Var, g2Var, g0Var3, eVar3, function19, function113, function125, function115, function114, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function126 = function112;
                            final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function127 = function19;
                            final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function128 = function113;
                            final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function129 = function115;
                            final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function130 = function114;
                            d9 d9VarB = t8.b(eVar5.r(), coroutineContext, h0VarA0, 0, 1);
                            Object objR03 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR03 == aVar.a()) {
                                objR03 = a6.b(0.0f);
                                h0VarA0.h0(objR03);
                            }
                            b5 b5Var = (b5) objR03;
                            Object objR04 = h0VarA0.r0();
                            if (objR04 == aVar.a()) {
                                g0Var4 = g0Var3;
                                objR04 = t8.l(Boolean.FALSE, null, 2, null);
                                h0VarA0.h0(objR04);
                            } else {
                                g0Var4 = g0Var3;
                            }
                            e5 e5Var3 = (e5) objR04;
                            boolean z10 = ((List) d9VarB.getValue()).size() > 1;
                            boolean zM = h0VarA0.M(d9VarB) | h0VarA0.t0(eVar5);
                            Object objR05 = h0VarA0.r0();
                            if (zM || objR05 == aVar.a()) {
                                objR05 = new a(eVar5, d9VarB, b5Var, e5Var3, null);
                                e5Var = e5Var3;
                                h0VarA0.h0(objR05);
                            } else {
                                e5Var = e5Var3;
                            }
                            androidx.compose.ui.e eVar6 = eVar3;
                            e3.b.b(z10, (Function2) objR05, h0VarA0, 0, 0);
                            boolean zT0 = h0VarA0.t0(t2Var) | h0VarA0.t0(o0Var);
                            Object objR06 = h0VarA0.r0();
                            if (zT0 || objR06 == aVar.a()) {
                                objR06 = new Function1() { // from class: androidx.navigation.compose.a1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return e1.i0(t2Var, o0Var, (s1) obj);
                                    }
                                };
                                h0VarA0.h0(objR06);
                            }
                            y1.d(o0Var, (Function1) objR06, h0VarA0, 0);
                            androidx.compose.runtime.saveable.n nVarB = androidx.compose.runtime.saveable.v.b(h0VarA0, 0);
                            final d9 d9VarB2 = t8.b(t2Var.S(), null, h0VarA0, 0, 1);
                            Object objR07 = h0VarA0.r0();
                            if (objR07 == aVar.a()) {
                                objR07 = t8.e(new Function0() { // from class: androidx.navigation.compose.b1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return e1.l0(d9VarB2);
                                    }
                                });
                                h0VarA0.h0(objR07);
                            }
                            final d9 d9Var = (d9) objR07;
                            androidx.navigation.p0 p0Var = (androidx.navigation.p0) CollectionsKt.A3((List) d9Var.getValue());
                            Object objR08 = h0VarA0.r0();
                            if (objR08 == aVar.a()) {
                                objR08 = w2.d();
                                h0VarA0.h0(objR08);
                            }
                            final androidx.collection.l2 l2Var = (androidx.collection.l2) objR08;
                            if (p0Var != null) {
                                h0VarA0.N(-1797563167);
                                boolean zT02 = h0VarA0.t0(eVar5) | ((((i19 & 3670016) ^ 1572864) > 1048576 && h0VarA0.M(function126)) || (i19 & 1572864) == 1048576) | ((57344 & i19) == 16384);
                                Object objR09 = h0VarA0.r0();
                                if (zT02 || objR09 == aVar.a()) {
                                    objR09 = new Function1() { // from class: androidx.navigation.compose.c1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return e1.n0(eVar5, function126, function127, e5Var, (androidx.compose.animation.m) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR09);
                                }
                                final Function1 function131 = (Function1) objR09;
                                function118 = function127;
                                boolean zT03 = h0VarA0.t0(eVar5) | ((((i19 & 29360128) ^ 12582912) > 8388608 && h0VarA0.M(function129)) || (i19 & 12582912) == 8388608) | ((458752 & i19) == 131072);
                                Object objR010 = h0VarA0.r0();
                                if (zT03 || objR010 == aVar.a()) {
                                    objR010 = new Function1() { // from class: androidx.navigation.compose.d1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return e1.o0(eVar5, function129, function128, e5Var, (androidx.compose.animation.m) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR010);
                                }
                                final Function1 function132 = (Function1) objR010;
                                function116 = function129;
                                boolean z11 = (234881024 & i19) == 67108864;
                                Object objR011 = h0VarA0.r0();
                                if (z11 || objR011 == aVar.a()) {
                                    objR011 = new Function1() { // from class: androidx.navigation.compose.b0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return e1.p0(function130, (androidx.compose.animation.m) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR011);
                                }
                                final Function1 function133 = (Function1) objR011;
                                Boolean bool = Boolean.TRUE;
                                boolean zT04 = h0VarA0.t0(eVar5);
                                function117 = function130;
                                Object objR012 = h0VarA0.r0();
                                final e5 e5Var4 = e5Var;
                                if (zT04 || objR012 == aVar.a()) {
                                    objR012 = new Function1() { // from class: androidx.navigation.compose.c0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return new e1.g(d9Var, eVar5);
                                        }
                                    };
                                    h0VarA0.h0(objR012);
                                }
                                y1.d(bool, (Function1) objR012, h0VarA0, 6);
                                Object objR013 = h0VarA0.r0();
                                if (objR013 == aVar.a()) {
                                    objR013 = new l2(p0Var);
                                    h0VarA0.h0(objR013);
                                }
                                l2 l2Var2 = (l2) objR013;
                                n3 n3VarD = y3.D(l2Var2, "entry", h0VarA0, l2.f6722u | 48, 0);
                                if (g0(e5Var4)) {
                                    h0VarA0.N(-1795329152);
                                    Float fValueOf = Float.valueOf(b5Var.d());
                                    boolean zM2 = h0VarA0.M(d9VarB) | h0VarA0.t0(l2Var2);
                                    Object objR014 = h0VarA0.r0();
                                    function119 = function128;
                                    if (zM2 || objR014 == aVar.a()) {
                                        objR014 = new b(l2Var2, d9VarB, b5Var, null);
                                        h0VarA0.h0(objR014);
                                    }
                                    y1.i(fValueOf, (Function2) objR014, h0VarA0, 0);
                                    h0VarA0.J();
                                    i21 = 0;
                                    nVar2 = null;
                                } else {
                                    function119 = function128;
                                    h0VarA0.N(-1794910745);
                                    boolean zT05 = h0VarA0.t0(l2Var2) | h0VarA0.t0(p0Var) | h0VarA0.M(n3VarD);
                                    Object objR015 = h0VarA0.r0();
                                    if (zT05 || objR015 == aVar.a()) {
                                        nVar2 = null;
                                        objR015 = new c(l2Var2, p0Var, n3VarD, null);
                                        h0VarA0.h0(objR015);
                                    } else {
                                        nVar2 = null;
                                    }
                                    i21 = 0;
                                    y1.i(p0Var, (Function2) objR015, h0VarA0, 0);
                                    h0VarA0.J();
                                }
                                boolean zT06 = h0VarA0.t0(l2Var) | h0VarA0.t0(eVar5) | h0VarA0.M(function131) | h0VarA0.M(function132) | h0VarA0.M(function133);
                                Object objR016 = h0VarA0.r0();
                                if (zT06 || objR016 == aVar.a()) {
                                    final androidx.navigation.compose.e eVar7 = eVar5;
                                    objR016 = new Function1() { // from class: androidx.navigation.compose.d0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return e1.s0(l2Var, eVar7, function131, function132, function133, d9Var, e5Var4, (androidx.compose.animation.m) obj);
                                        }
                                    };
                                    e5Var2 = e5Var4;
                                    h0VarA0.h0(objR016);
                                } else {
                                    e5Var2 = e5Var4;
                                }
                                Function1 function134 = (Function1) objR016;
                                Object objR017 = h0VarA0.r0();
                                if (objR017 == aVar.a()) {
                                    objR017 = new l0();
                                    h0VarA0.h0(objR017);
                                }
                                androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(820763100, true, new d(l2Var2, p0Var, nVarB, e5Var2, d9Var), h0VarA0, 54);
                                int i22 = (i19 & 7168) | ((i19 >> 3) & org.objectweb.asm.w.Y1) | 221184;
                                i20 = i21;
                                nVar = nVar2;
                                eVar4 = eVar6;
                                androidx.compose.ui.g0 g0Var6 = g0Var4;
                                androidx.compose.animation.i.a(n3VarD, g0Var6, function134, eVar4, (Function1) objR017, gVarE, h0VarA0, i22, 0);
                                g0Var5 = g0Var6;
                                Object objP = n3VarD.p();
                                Object objY = n3VarD.y();
                                boolean zM3 = h0VarA0.M(n3VarD) | h0VarA0.t0(t2Var) | h0VarA0.t0(p0Var) | h0VarA0.t0(eVar5) | h0VarA0.t0(l2Var);
                                Object objR018 = h0VarA0.r0();
                                if (zM3 || objR018 == aVar.a()) {
                                    objR018 = new e(n3VarD, t2Var, p0Var, l2Var, d9Var, eVar5, null);
                                    h0VarA0.h0(objR018);
                                }
                                y1.h(objP, objY, (Function2) objR018, h0VarA0, i20);
                                h0VarA0.J();
                            } else {
                                function116 = function129;
                                function117 = function130;
                                function118 = function127;
                                function119 = function128;
                                g0Var5 = g0Var4;
                                eVar4 = eVar6;
                                i20 = 0;
                                nVar = null;
                                h0VarA0.N(-1789758886);
                                h0VarA0.J();
                            }
                            t3 t3VarF2 = t2Var.P().f("dialog");
                            n nVar3 = t3VarF2 instanceof n ? (n) t3VarF2 : nVar;
                            if (nVar3 == null) {
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                o7 o7VarC03 = h0VarA0.c0();
                                if (o7VarC03 != null) {
                                    final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function135 = function116;
                                    final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function136 = function118;
                                    final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function137 = function119;
                                    final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function138 = function117;
                                    ((m6) o7VarC03).a(new Function2() { // from class: androidx.navigation.compose.w0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return e1.u0(t2Var, g2Var, g0Var5, eVar4, function136, function137, function126, function135, function138, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            function120 = function116;
                            function121 = function118;
                            function122 = function119;
                            m.f(nVar3, h0VarA0, i20);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            function123 = function126;
                            function124 = function117;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.x0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return e1.v0(t2Var, g2Var, g0Var5, eVar4, function121, function122, function123, function120, function124, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    function16 = function1;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    if ((i10 & 1572864) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i17 = i11 & 256;
                    if (i17 != 0) {
                    }
                    i18 = i12;
                    if ((i12 & 38347923) == 38347922) {
                        h0VarA0.u0();
                        if ((i10 & 1) != 0) {
                            if (i13 != 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i15 == 0) {
                            }
                            if (i16 == 0) {
                            }
                            if ((i11 & 64) != 0) {
                            }
                            if ((i11 & 128) == 0) {
                            }
                            eVar3 = eVarC;
                            function112 = function18;
                            g0Var3 = g0Var2;
                            function113 = function110;
                            coroutineContext = null;
                            if (i17 == 0) {
                            }
                            function115 = function111;
                            i19 = i18;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            final androidx.lifecycle.o0 o0Var2 = (androidx.lifecycle.o0) h0VarA0.f0(androidx.lifecycle.compose.d0.c());
                            o2VarC = androidx.lifecycle.viewmodel.compose.b.f46991a.c(h0VarA0, androidx.lifecycle.viewmodel.compose.b.f46993c);
                            if (o2VarC != null) {
                            }
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                eVar2 = eVar;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                function16 = function1;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i17 = i11 & 256;
                if (i17 != 0) {
                }
                i18 = i12;
                if ((i12 & 38347923) == 38347922) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            eVar2 = eVar;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            function16 = function1;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i17 = i11 & 256;
            if (i17 != 0) {
            }
            i18 = i12;
            if ((i12 & 38347923) == 38347922) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        eVar2 = eVar;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        function16 = function1;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i17 = i11 & 256;
        if (i17 != 0) {
        }
        i18 = i12;
        if ((i12 & 38347923) == 38347922) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final androidx.compose.animation.p0 G0(a2 a2Var, androidx.compose.animation.m<androidx.navigation.p0> mVar) {
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1L1;
        if (a2Var instanceof e.b) {
            Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function1Z0 = ((e.b) a2Var).z0();
            if (function1Z0 != null) {
                return function1Z0.invoke(mVar);
            }
            return null;
        }
        if (!(a2Var instanceof d.a) || (function1L1 = ((d.a) a2Var).l1()) == null) {
            return null;
        }
        return function1L1.invoke(mVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(@qd.l final t2 t2Var, @qd.l final Object obj, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, @qd.m KClass<?> kClass, @qd.m Map<KType, g3<?>> map, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function15, @qd.l final Function1<? super i2, Unit> function16, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        androidx.compose.ui.e eVar2;
        int i15;
        int i16;
        Map<KType, g3<?>> mapZ;
        int i17;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        KClass<?> kClass2;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function18;
        int i23;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function19;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function110;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function111;
        androidx.compose.ui.g0 g0Var3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function112;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function113;
        androidx.compose.ui.e eVar3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function114;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function115;
        boolean zM;
        Object objR0;
        androidx.compose.runtime.h0 h0Var2;
        final Map<KType, g3<?>> map2;
        final KClass<?> kClass3;
        final androidx.compose.ui.g0 g0Var4;
        final androidx.compose.ui.e eVar4;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function116;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function117;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function118;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function119;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function120;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1476019057);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(t2Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.t0(obj) ? 32 : 16;
        }
        int i24 = i12 & 4;
        if (i24 != 0) {
            i13 |= 384;
        } else {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    eVar2 = eVar;
                    i13 |= h0VarA0.M(eVar2) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.t0(kClass) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        mapZ = map;
                    } else {
                        mapZ = map;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.t0(mapZ) ? 131072 : 65536;
                        }
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                        function17 = function1;
                    } else {
                        function17 = function1;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function17) ? 1048576 : 524288;
                        }
                    }
                    i18 = i12 & 128;
                    if (i18 == 0) {
                        i13 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.t0(function12) ? 8388608 : 4194304;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.t0(function13)) ? 67108864 : 33554432;
                    }
                    if ((i10 & 805306368) == 0) {
                        i13 |= ((i12 & 512) == 0 && h0VarA0.t0(function14)) ? 536870912 : 268435456;
                    }
                    i19 = i12 & 1024;
                    if (i19 == 0) {
                        i21 = i11 | 6;
                        i20 = i19;
                    } else if ((i11 & 6) == 0) {
                        i20 = i19;
                        i21 = i11 | (h0VarA0.t0(function15) ? 4 : 2);
                    } else {
                        i20 = i19;
                        i21 = i11;
                    }
                    if ((i12 & 2048) == 0) {
                        i21 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i21 |= h0VarA0.t0(function16) ? 32 : 16;
                    }
                    i22 = i21;
                    if ((i13 & 306783379) != 306783378 && (i22 & 19) == 18 && h0VarA0.n()) {
                        h0VarA0.E();
                        function117 = function12;
                        function120 = function15;
                        h0Var2 = h0VarA0;
                        map2 = mapZ;
                        function116 = function17;
                        g0Var4 = g0Var2;
                        eVar4 = eVar2;
                        kClass3 = kClass;
                        function118 = function13;
                        function119 = function14;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) != 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i24 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                            androidx.compose.ui.e eVarC = i14 == 0 ? androidx.compose.ui.e.f31990a.C() : eVar2;
                            kClass2 = i15 == 0 ? null : kClass;
                            if (i16 != 0) {
                                mapZ = MapsKt.z();
                            }
                            if (i17 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new h0();
                                    h0VarA0.h0(objR02);
                                }
                                function17 = (Function1) objR02;
                            }
                            if (i18 == 0) {
                                Object objR03 = h0VarA0.r0();
                                if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new i0();
                                    h0VarA0.h0(objR03);
                                }
                                function18 = (Function1) objR03;
                            } else {
                                function18 = function12;
                            }
                            if ((i12 & 256) == 0) {
                                i23 = i13 & (-234881025);
                                function19 = function17;
                            } else {
                                i23 = i13;
                                function19 = function13;
                            }
                            if ((i12 & 512) == 0) {
                                i23 &= -1879048193;
                                function110 = function18;
                            } else {
                                function110 = function14;
                            }
                            if (i20 == 0) {
                                g0Var3 = g0Var5;
                                function112 = function110;
                                function113 = function19;
                                eVar3 = eVarC;
                                function114 = function18;
                                function115 = function17;
                                function111 = null;
                            } else {
                                function111 = function15;
                                g0Var3 = g0Var5;
                                function112 = function110;
                                function113 = function19;
                                eVar3 = eVarC;
                                function114 = function18;
                                function115 = function17;
                            }
                            i13 = i23;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 256) != 0) {
                                i13 &= -234881025;
                            }
                            if ((i12 & 512) != 0) {
                                i13 &= -1879048193;
                            }
                            kClass2 = kClass;
                            function114 = function12;
                            function113 = function13;
                            function112 = function14;
                            function111 = function15;
                            function115 = function17;
                            g0Var3 = g0Var2;
                            eVar3 = eVar2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1476019057, i13, i22, "androidx.navigation.compose.NavHost (NavHost.kt:354)");
                        }
                        zM = h0VarA0.M(kClass2) | h0VarA0.M(obj) | ((i22 & org.objectweb.asm.w.Y1) != 32);
                        objR0 = h0VarA0.r0();
                        if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            i2 i2Var = new i2(t2Var.P(), obj, kClass2, mapZ);
                            function16.invoke(i2Var);
                            objR0 = i2Var.d();
                            h0VarA0.h0(objR0);
                        }
                        g2 g2Var = (g2) objR0;
                        int i25 = i13 >> 6;
                        h0Var2 = h0VarA0;
                        G(t2Var, g2Var, g0Var3, eVar3, function115, function114, function113, function112, function111, h0Var2, (i13 & 8078) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (i25 & 29360128) | ((i22 << 24) & 234881024), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        map2 = mapZ;
                        kClass3 = kClass2;
                        g0Var4 = g0Var3;
                        eVar4 = eVar3;
                        function116 = function115;
                        function117 = function114;
                        function118 = function113;
                        function119 = function112;
                        function120 = function111;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.j0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return e1.U(t2Var, obj, g0Var4, eVar4, kClass3, map2, function116, function117, function118, function119, function120, function16, i10, i11, i12, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                i18 = i12 & 128;
                if (i18 == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i19 = i12 & 1024;
                if (i19 == 0) {
                }
                if ((i12 & 2048) == 0) {
                }
                i22 = i21;
                if ((i13 & 306783379) != 306783378) {
                    h0VarA0.u0();
                    if ((i10 & 1) != 0) {
                        if (i24 == 0) {
                        }
                        if (i14 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i16 != 0) {
                        }
                        if (i17 != 0) {
                        }
                        if (i18 == 0) {
                        }
                        if ((i12 & 256) == 0) {
                        }
                        if ((i12 & 512) == 0) {
                        }
                        if (i20 == 0) {
                        }
                        i13 = i23;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        zM = h0VarA0.M(kClass2) | h0VarA0.M(obj) | ((i22 & org.objectweb.asm.w.Y1) != 32);
                        objR0 = h0VarA0.r0();
                        if (!zM) {
                            i2 i2Var2 = new i2(t2Var.P(), obj, kClass2, mapZ);
                            function16.invoke(i2Var2);
                            objR0 = i2Var2.d();
                            h0VarA0.h0(objR0);
                            g2 g2Var2 = (g2) objR0;
                            int i252 = i13 >> 6;
                            h0Var2 = h0VarA0;
                            G(t2Var, g2Var2, g0Var3, eVar3, function115, function114, function113, function112, function111, h0Var2, (i13 & 8078) | (57344 & i252) | (458752 & i252) | (3670016 & i252) | (i252 & 29360128) | ((i22 << 24) & 234881024), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            map2 = mapZ;
                            kClass3 = kClass2;
                            g0Var4 = g0Var3;
                            eVar4 = eVar3;
                            function116 = function115;
                            function117 = function114;
                            function118 = function113;
                            function119 = function112;
                            function120 = function111;
                        }
                    }
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            eVar2 = eVar;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            i18 = i12 & 128;
            if (i18 == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i19 = i12 & 1024;
            if (i19 == 0) {
            }
            if ((i12 & 2048) == 0) {
            }
            i22 = i21;
            if ((i13 & 306783379) != 306783378) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        eVar2 = eVar;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        i18 = i12 & 128;
        if (i18 == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i19 = i12 & 1024;
        if (i19 == 0) {
        }
        if ((i12 & 2048) == 0) {
        }
        i22 = i21;
        if ((i13 & 306783379) != 306783378) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final androidx.compose.animation.l2 H0(a2 a2Var, androidx.compose.animation.m<androidx.navigation.p0> mVar) {
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function1M1;
        if (a2Var instanceof e.b) {
            Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function1A0 = ((e.b) a2Var).A0();
            if (function1A0 != null) {
                return function1A0.invoke(mVar);
            }
            return null;
        }
        if (!(a2Var instanceof d.a) || (function1M1 = ((d.a) a2Var).m1()) == null) {
            return null;
        }
        return function1M1.invoke(mVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of NavHost that supports sizeTransform")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void I(final t2 t2Var, final String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, final Function1 function15, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        t2 t2Var2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.ui.e eVarC;
        int i14;
        String str3;
        int i15;
        Function1 function16;
        int i16;
        Function1 function17;
        Function1 function18;
        Function1 function19;
        Function1 function110;
        androidx.compose.ui.e eVar2;
        Function1 function111;
        String str4;
        int i17;
        int i18;
        int i19;
        androidx.compose.ui.g0 g0Var3;
        Function1 function112;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0Var2;
        final String str5;
        final androidx.compose.ui.g0 g0Var4;
        final androidx.compose.ui.e eVar3;
        final Function1 function113;
        final Function1 function114;
        final Function1 function115;
        final Function1 function116;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(410432995);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            t2Var2 = t2Var;
        } else {
            t2Var2 = t2Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(t2Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(str) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 != 0) {
            i12 |= 384;
        } else {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    eVarC = eVar;
                    i12 |= h0VarA0.M(eVarC) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        str3 = str2;
                        i12 |= h0VarA0.M(str3) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                        function16 = function1;
                    } else {
                        function16 = function1;
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.t0(function16) ? 131072 : 65536;
                        }
                    }
                    i16 = i11 & 64;
                    if (i16 == 0) {
                        i12 |= 1572864;
                        function17 = function12;
                    } else {
                        function17 = function12;
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function17) ? 1048576 : 524288;
                        }
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= ((i11 & 128) == 0 && h0VarA0.t0(function13)) ? 8388608 : 4194304;
                    }
                    if ((i10 & 100663296) == 0) {
                        i12 |= ((i11 & 256) == 0 && h0VarA0.t0(function14)) ? 67108864 : 33554432;
                    }
                    if ((i11 & 512) == 0) {
                        i12 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        i12 |= h0VarA0.t0(function15) ? 536870912 : 268435456;
                    }
                    int i21 = i12;
                    if ((i12 & 306783379) == 306783378 || !h0VarA0.n()) {
                        h0VarA0.u0();
                        if ((i10 & 1) != 0 || h0VarA0.H()) {
                            if (i20 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                eVarC = androidx.compose.ui.e.f31990a.C();
                            }
                            if (i14 != 0) {
                                str3 = null;
                            }
                            if (i15 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new e0();
                                    h0VarA0.h0(objR02);
                                }
                                function16 = (Function1) objR02;
                            }
                            if (i16 != 0) {
                                Object objR03 = h0VarA0.r0();
                                if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new f0();
                                    h0VarA0.h0(objR03);
                                }
                                function17 = (Function1) objR03;
                            }
                            if ((i11 & 128) == 0) {
                                i21 &= -29360129;
                                function18 = function16;
                            } else {
                                function18 = function13;
                            }
                            if ((i11 & 256) == 0) {
                                function19 = function18;
                                function110 = function16;
                                eVar2 = eVarC;
                                function111 = function17;
                                str4 = str3;
                                i17 = i21 & (-234881025);
                                i18 = 410432995;
                                i19 = 16384;
                                g0Var3 = g0Var2;
                                function112 = function111;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i18, i17, -1, "androidx.navigation.compose.NavHost (NavHost.kt:142)");
                                }
                                z10 = ((i17 & 57344) != i19) | ((i17 & org.objectweb.asm.w.Y1) != 32) | ((1879048192 & i17) == 536870912);
                                objR0 = h0VarA0.r0();
                                if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    i2 i2Var = new i2(t2Var2.P(), str, str4);
                                    function15.invoke(i2Var);
                                    objR0 = i2Var.d();
                                    h0VarA0.h0(objR0);
                                }
                                int i22 = i17 & 8078;
                                int i23 = i17 >> 3;
                                h0Var2 = h0VarA0;
                                G(t2Var2, (g2) objR0, g0Var3, eVar2, function110, function111, function19, function112, null, h0Var2, (57344 & i23) | i22 | (458752 & i23) | (3670016 & i23) | (i23 & 29360128), 256);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                str5 = str4;
                                g0Var4 = g0Var3;
                                eVar3 = eVar2;
                                function113 = function110;
                                function114 = function111;
                                function115 = function19;
                                function116 = function112;
                            } else {
                                function19 = function18;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 128) != 0) {
                                i21 &= -29360129;
                            }
                            if ((i11 & 256) != 0) {
                                i21 &= -234881025;
                            }
                            function19 = function13;
                        }
                        function110 = function16;
                        eVar2 = eVarC;
                        function111 = function17;
                        str4 = str3;
                        i17 = i21;
                        i18 = 410432995;
                        i19 = 16384;
                        function112 = function14;
                        g0Var3 = g0Var2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        z10 = ((i17 & 57344) != i19) | ((i17 & org.objectweb.asm.w.Y1) != 32) | ((1879048192 & i17) == 536870912);
                        objR0 = h0VarA0.r0();
                        if (!z10) {
                            i2 i2Var2 = new i2(t2Var2.P(), str, str4);
                            function15.invoke(i2Var2);
                            objR0 = i2Var2.d();
                            h0VarA0.h0(objR0);
                            int i222 = i17 & 8078;
                            int i232 = i17 >> 3;
                            h0Var2 = h0VarA0;
                            G(t2Var2, (g2) objR0, g0Var3, eVar2, function110, function111, function19, function112, null, h0Var2, (57344 & i232) | i222 | (458752 & i232) | (3670016 & i232) | (i232 & 29360128), 256);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            str5 = str4;
                            g0Var4 = g0Var3;
                            eVar3 = eVar2;
                            function113 = function110;
                            function114 = function111;
                            function115 = function19;
                            function116 = function112;
                        }
                    } else {
                        h0VarA0.E();
                        function116 = function14;
                        h0Var2 = h0VarA0;
                        g0Var4 = g0Var2;
                        eVar3 = eVarC;
                        function114 = function17;
                        function115 = function13;
                        function113 = function16;
                        str5 = str3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.g0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e1.r0(t2Var, str, g0Var4, eVar3, str5, function113, function114, function115, function116, function15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                str3 = str2;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i11 & 512) == 0) {
                }
                int i212 = i12;
                if ((i12 & 306783379) == 306783378) {
                    h0VarA0.u0();
                    if ((i10 & 1) != 0) {
                        if (i20 != 0) {
                        }
                        if (i13 != 0) {
                        }
                        if (i14 != 0) {
                        }
                        if (i15 != 0) {
                        }
                        if (i16 != 0) {
                        }
                        if ((i11 & 128) == 0) {
                        }
                        if ((i11 & 256) == 0) {
                        }
                    }
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            eVarC = eVar;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            str3 = str2;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i11 & 512) == 0) {
            }
            int i2122 = i12;
            if ((i12 & 306783379) == 306783378) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        eVarC = eVar;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        str3 = str2;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i11 & 512) == 0) {
        }
        int i21222 = i12;
        if ((i12 & 306783379) == 306783378) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010b  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void J(@qd.l final t2 t2Var, @qd.l final String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, @qd.m String str2, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function15, @qd.l final Function1<? super i2, Unit> function16, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        t2 t2Var2;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        androidx.compose.ui.e eVar2;
        int i15;
        String str3;
        int i16;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function17;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function18;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function19;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function110;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function111;
        androidx.compose.ui.g0 g0Var3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function112;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function113;
        androidx.compose.ui.e eVar3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function114;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function115;
        int i22;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0Var2;
        final String str4;
        final androidx.compose.ui.g0 g0Var4;
        final androidx.compose.ui.e eVar4;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function116;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function117;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function118;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function119;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function120;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1840250294);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
            t2Var2 = t2Var;
        } else {
            t2Var2 = t2Var;
            if ((i10 & 6) == 0) {
                i13 = (h0VarA0.t0(t2Var2) ? 4 : 2) | i10;
            } else {
                i13 = i10;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.M(str) ? 32 : 16;
        }
        int i23 = i12 & 4;
        if (i23 != 0) {
            i13 |= 384;
        } else {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    eVar2 = eVar;
                    i13 |= h0VarA0.M(eVar2) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        str3 = str2;
                        i13 |= h0VarA0.M(str3) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        function17 = function1;
                    } else {
                        function17 = function1;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.t0(function17) ? 131072 : 65536;
                        }
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function12) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i13 |= ((i12 & 128) == 0 && h0VarA0.t0(function13)) ? 8388608 : 4194304;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.t0(function14)) ? 67108864 : 33554432;
                    }
                    i18 = i12 & 512;
                    if (i18 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.t0(function15) ? 536870912 : 268435456;
                        }
                        if ((i12 & 1024) != 0) {
                            i20 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i20 = i11 | (h0VarA0.t0(function16) ? 4 : 2);
                        } else {
                            i20 = i11;
                        }
                        i21 = i13;
                        if ((i21 & 306783379) == 306783378 && (i20 & 3) == 2 && h0VarA0.n()) {
                            h0VarA0.E();
                            function119 = function14;
                            h0Var2 = h0VarA0;
                            function116 = function17;
                            str4 = str3;
                            g0Var4 = g0Var2;
                            eVar4 = eVar2;
                            function117 = function12;
                            function118 = function13;
                            function120 = function15;
                        } else {
                            h0VarA0.u0();
                            if ((i10 & 1) != 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i23 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                                androidx.compose.ui.e eVarC = i14 == 0 ? androidx.compose.ui.e.f31990a.C() : eVar2;
                                if (i15 != 0) {
                                    str3 = null;
                                }
                                if (i16 != 0) {
                                    Object objR02 = h0VarA0.r0();
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new o0();
                                        h0VarA0.h0(objR02);
                                    }
                                    function17 = (Function1) objR02;
                                }
                                if (i17 == 0) {
                                    Object objR03 = h0VarA0.r0();
                                    if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR03 = new p0();
                                        h0VarA0.h0(objR03);
                                    }
                                    function18 = (Function1) objR03;
                                } else {
                                    function18 = function12;
                                }
                                if ((i12 & 128) == 0) {
                                    i21 &= -29360129;
                                    function19 = function17;
                                } else {
                                    function19 = function13;
                                }
                                if ((i12 & 256) == 0) {
                                    i21 &= -234881025;
                                    function110 = function18;
                                } else {
                                    function110 = function14;
                                }
                                if (i19 == 0) {
                                    g0Var3 = g0Var5;
                                    function112 = function110;
                                    function113 = function17;
                                    eVar3 = eVarC;
                                    function111 = null;
                                } else {
                                    function111 = function15;
                                    g0Var3 = g0Var5;
                                    function112 = function110;
                                    function113 = function17;
                                    eVar3 = eVarC;
                                }
                                function114 = function18;
                                function115 = function19;
                                i22 = i21;
                            } else {
                                h0VarA0.E();
                                i22 = (i12 & 128) != 0 ? i21 & (-29360129) : i21;
                                if ((i12 & 256) != 0) {
                                    i22 &= -234881025;
                                }
                                function114 = function12;
                                function115 = function13;
                                function112 = function14;
                                function111 = function15;
                                function113 = function17;
                                g0Var3 = g0Var2;
                                eVar3 = eVar2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1840250294, i22, i20, "androidx.navigation.compose.NavHost (NavHost.kt:210)");
                            }
                            z10 = ((i22 & 57344) != 16384) | ((i22 & org.objectweb.asm.w.Y1) != 32) | ((i20 & 14) == 4);
                            objR0 = h0VarA0.r0();
                            if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                i2 i2Var = new i2(t2Var2.P(), str, str3);
                                function16.invoke(i2Var);
                                objR0 = i2Var.d();
                                h0VarA0.h0(objR0);
                            }
                            int i24 = i22 & 8078;
                            int i25 = i22 >> 3;
                            h0Var2 = h0VarA0;
                            G(t2Var2, (g2) objR0, g0Var3, eVar3, function113, function114, function115, function112, function111, h0Var2, i24 | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            str4 = str3;
                            g0Var4 = g0Var3;
                            eVar4 = eVar3;
                            function116 = function113;
                            function117 = function114;
                            function118 = function115;
                            function119 = function112;
                            function120 = function111;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.q0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return e1.O(t2Var, str, g0Var4, eVar4, str4, function116, function117, function118, function119, function120, function16, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i19 = i18;
                    if ((i12 & 1024) != 0) {
                    }
                    i21 = i13;
                    if ((i21 & 306783379) == 306783378) {
                        h0VarA0.u0();
                        if ((i10 & 1) != 0) {
                            if (i23 == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i15 != 0) {
                            }
                            if (i16 != 0) {
                            }
                            if (i17 == 0) {
                            }
                            if ((i12 & 128) == 0) {
                            }
                            if ((i12 & 256) == 0) {
                            }
                            if (i19 == 0) {
                            }
                            function114 = function18;
                            function115 = function19;
                            i22 = i21;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            z10 = ((i22 & 57344) != 16384) | ((i22 & org.objectweb.asm.w.Y1) != 32) | ((i20 & 14) == 4);
                            objR0 = h0VarA0.r0();
                            if (!z10) {
                                i2 i2Var2 = new i2(t2Var2.P(), str, str3);
                                function16.invoke(i2Var2);
                                objR0 = i2Var2.d();
                                h0VarA0.h0(objR0);
                                int i242 = i22 & 8078;
                                int i252 = i22 >> 3;
                                h0Var2 = h0VarA0;
                                G(t2Var2, (g2) objR0, g0Var3, eVar3, function113, function114, function115, function112, function111, h0Var2, i242 | (57344 & i252) | (458752 & i252) | (3670016 & i252) | (29360128 & i252) | (i252 & 234881024), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                str4 = str3;
                                g0Var4 = g0Var3;
                                eVar4 = eVar3;
                                function116 = function113;
                                function117 = function114;
                                function118 = function115;
                                function119 = function112;
                                function120 = function111;
                            }
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                str3 = str2;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i18 = i12 & 512;
                if (i18 != 0) {
                }
                i19 = i18;
                if ((i12 & 1024) != 0) {
                }
                i21 = i13;
                if ((i21 & 306783379) == 306783378) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            eVar2 = eVar;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            str3 = str2;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i18 = i12 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            if ((i12 & 1024) != 0) {
            }
            i21 = i13;
            if ((i21 & 306783379) == 306783378) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        eVar2 = eVar;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        str3 = str2;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i18 = i12 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        if ((i12 & 1024) != 0) {
        }
        i21 = i13;
        if ((i21 & 306783379) == 306783378) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of NavHost that supports AnimatedContent")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void K(final t2 t2Var, final String str, androidx.compose.ui.g0 g0Var, String str2, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        t2 t2Var2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        String str3;
        final String str4;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0Var2;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(141827520);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            t2Var2 = t2Var;
        } else {
            t2Var2 = t2Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(t2Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(str) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= 384;
        } else {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    str3 = str2;
                    i12 |= h0VarA0.M(str3) ? 2048 : 1024;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.t0(function1) ? 16384 : 8192;
                }
                if ((i12 & 9363) == 9362 && h0VarA0.n()) {
                    h0VarA0.E();
                    h0Var2 = h0VarA0;
                    str4 = str3;
                } else {
                    if (i14 != 0) {
                        g0Var2 = androidx.compose.ui.g0.O;
                    }
                    str4 = i13 == 0 ? null : str3;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(141827520, i12, -1, "androidx.navigation.compose.NavHost (NavHost.kt:90)");
                    }
                    z10 = ((i12 & 7168) != 2048) | ((i12 & org.objectweb.asm.w.Y1) != 32) | ((57344 & i12) == 16384);
                    objR0 = h0VarA0.r0();
                    if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        i2 i2Var = new i2(t2Var2.P(), str, str4);
                        function1.invoke(i2Var);
                        objR0 = i2Var.d();
                        h0VarA0.h0(objR0);
                    }
                    h0Var2 = h0VarA0;
                    G(t2Var2, (g2) objR0, g0Var2, null, null, null, null, null, null, h0Var2, i12 & 910, 504);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                }
                final androidx.compose.ui.g0 g0Var3 = g0Var2;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.s0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return e1.M(t2Var, str, g0Var3, str4, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            str3 = str2;
            if ((i11 & 16) != 0) {
            }
            if ((i12 & 9363) == 9362) {
                if (i14 != 0) {
                }
                if (i13 == 0) {
                }
                if (androidx.compose.runtime.j0.G()) {
                }
                z10 = ((i12 & 7168) != 2048) | ((i12 & org.objectweb.asm.w.Y1) != 32) | ((57344 & i12) == 16384);
                objR0 = h0VarA0.r0();
                if (!z10) {
                    i2 i2Var2 = new i2(t2Var2.P(), str, str4);
                    function1.invoke(i2Var2);
                    objR0 = i2Var2.d();
                    h0VarA0.h0(objR0);
                    h0Var2 = h0VarA0;
                    G(t2Var2, (g2) objR0, g0Var2, null, null, null, null, null, null, h0Var2, i12 & 910, 504);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
            final androidx.compose.ui.g0 g0Var32 = g0Var2;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        str3 = str2;
        if ((i11 & 16) != 0) {
        }
        if ((i12 & 9363) == 9362) {
        }
        final androidx.compose.ui.g0 g0Var322 = g0Var2;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void L(@qd.l final t2 t2Var, @qd.l final KClass<?> kClass, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, @qd.m KClass<?> kClass2, @qd.m Map<KType, g3<?>> map, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function1, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function12, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function13, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function14, @qd.m Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function15, @qd.l final Function1<? super i2, Unit> function16, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        androidx.compose.ui.e eVar2;
        int i15;
        int i16;
        Map<KType, g3<?>> mapZ;
        int i17;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        KClass<?> kClass3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function18;
        int i23;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function19;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function110;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function111;
        androidx.compose.ui.g0 g0Var3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function112;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function113;
        androidx.compose.ui.e eVar3;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function114;
        Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function115;
        boolean zM;
        Object objR0;
        androidx.compose.runtime.h0 h0Var2;
        final Map<KType, g3<?>> map2;
        final KClass<?> kClass4;
        final androidx.compose.ui.g0 g0Var4;
        final androidx.compose.ui.e eVar4;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function116;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function117;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.n0> function118;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.p0> function119;
        final Function1<androidx.compose.animation.m<androidx.navigation.p0>, androidx.compose.animation.l2> function120;
        o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(750467758);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(t2Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.t0(kClass) ? 32 : 16;
        }
        int i24 = i12 & 4;
        if (i24 != 0) {
            i13 |= 384;
        } else {
            if ((i10 & 384) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    eVar2 = eVar;
                    i13 |= h0VarA0.M(eVar2) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.t0(kClass2) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        mapZ = map;
                    } else {
                        mapZ = map;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.t0(mapZ) ? 131072 : 65536;
                        }
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                        function17 = function1;
                    } else {
                        function17 = function1;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function17) ? 1048576 : 524288;
                        }
                    }
                    i18 = i12 & 128;
                    if (i18 == 0) {
                        i13 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.t0(function12) ? 8388608 : 4194304;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.t0(function13)) ? 67108864 : 33554432;
                    }
                    if ((i10 & 805306368) == 0) {
                        i13 |= ((i12 & 512) == 0 && h0VarA0.t0(function14)) ? 536870912 : 268435456;
                    }
                    i19 = i12 & 1024;
                    if (i19 == 0) {
                        i21 = i11 | 6;
                        i20 = i19;
                    } else if ((i11 & 6) == 0) {
                        i20 = i19;
                        i21 = i11 | (h0VarA0.t0(function15) ? 4 : 2);
                    } else {
                        i20 = i19;
                        i21 = i11;
                    }
                    if ((i12 & 2048) == 0) {
                        i21 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i21 |= h0VarA0.t0(function16) ? 32 : 16;
                    }
                    i22 = i21;
                    if ((i13 & 306783379) != 306783378 && (i22 & 19) == 18 && h0VarA0.n()) {
                        h0VarA0.E();
                        function117 = function12;
                        function120 = function15;
                        h0Var2 = h0VarA0;
                        map2 = mapZ;
                        function116 = function17;
                        g0Var4 = g0Var2;
                        eVar4 = eVar2;
                        kClass4 = kClass2;
                        function118 = function13;
                        function119 = function14;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) != 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i24 == 0 ? androidx.compose.ui.g0.O : g0Var2;
                            androidx.compose.ui.e eVarC = i14 == 0 ? androidx.compose.ui.e.f31990a.C() : eVar2;
                            kClass3 = i15 == 0 ? null : kClass2;
                            if (i16 != 0) {
                                mapZ = MapsKt.z();
                            }
                            if (i17 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new t0();
                                    h0VarA0.h0(objR02);
                                }
                                function17 = (Function1) objR02;
                            }
                            if (i18 == 0) {
                                Object objR03 = h0VarA0.r0();
                                if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new u0();
                                    h0VarA0.h0(objR03);
                                }
                                function18 = (Function1) objR03;
                            } else {
                                function18 = function12;
                            }
                            if ((i12 & 256) == 0) {
                                i23 = i13 & (-234881025);
                                function19 = function17;
                            } else {
                                i23 = i13;
                                function19 = function13;
                            }
                            if ((i12 & 512) == 0) {
                                i23 &= -1879048193;
                                function110 = function18;
                            } else {
                                function110 = function14;
                            }
                            if (i20 == 0) {
                                g0Var3 = g0Var5;
                                function112 = function110;
                                function113 = function19;
                                eVar3 = eVarC;
                                function114 = function18;
                                function115 = function17;
                                function111 = null;
                            } else {
                                function111 = function15;
                                g0Var3 = g0Var5;
                                function112 = function110;
                                function113 = function19;
                                eVar3 = eVarC;
                                function114 = function18;
                                function115 = function17;
                            }
                            i13 = i23;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 256) != 0) {
                                i13 &= -234881025;
                            }
                            if ((i12 & 512) != 0) {
                                i13 &= -1879048193;
                            }
                            kClass3 = kClass2;
                            function114 = function12;
                            function113 = function13;
                            function112 = function14;
                            function111 = function15;
                            function115 = function17;
                            g0Var3 = g0Var2;
                            eVar3 = eVar2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(750467758, i13, i22, "androidx.navigation.compose.NavHost (NavHost.kt:282)");
                        }
                        zM = h0VarA0.M(kClass3) | h0VarA0.M(kClass) | ((i22 & org.objectweb.asm.w.Y1) != 32);
                        objR0 = h0VarA0.r0();
                        if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            i2 i2Var = new i2(t2Var.P(), kClass, kClass3, mapZ);
                            function16.invoke(i2Var);
                            objR0 = i2Var.d();
                            h0VarA0.h0(objR0);
                        }
                        g2 g2Var = (g2) objR0;
                        int i25 = i13 >> 6;
                        h0Var2 = h0VarA0;
                        G(t2Var, g2Var, g0Var3, eVar3, function115, function114, function113, function112, function111, h0Var2, (i13 & 8078) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (i25 & 29360128) | ((i22 << 24) & 234881024), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        map2 = mapZ;
                        kClass4 = kClass3;
                        g0Var4 = g0Var3;
                        eVar4 = eVar3;
                        function116 = function115;
                        function117 = function114;
                        function118 = function113;
                        function119 = function112;
                        function120 = function111;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.v0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e1.R(t2Var, kClass, g0Var4, eVar4, kClass4, map2, function116, function117, function118, function119, function120, function16, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                i18 = i12 & 128;
                if (i18 == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i19 = i12 & 1024;
                if (i19 == 0) {
                }
                if ((i12 & 2048) == 0) {
                }
                i22 = i21;
                if ((i13 & 306783379) != 306783378) {
                    h0VarA0.u0();
                    if ((i10 & 1) != 0) {
                        if (i24 == 0) {
                        }
                        if (i14 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if (i16 != 0) {
                        }
                        if (i17 != 0) {
                        }
                        if (i18 == 0) {
                        }
                        if ((i12 & 256) == 0) {
                        }
                        if ((i12 & 512) == 0) {
                        }
                        if (i20 == 0) {
                        }
                        i13 = i23;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        zM = h0VarA0.M(kClass3) | h0VarA0.M(kClass) | ((i22 & org.objectweb.asm.w.Y1) != 32);
                        objR0 = h0VarA0.r0();
                        if (!zM) {
                            i2 i2Var2 = new i2(t2Var.P(), kClass, kClass3, mapZ);
                            function16.invoke(i2Var2);
                            objR0 = i2Var2.d();
                            h0VarA0.h0(objR0);
                            g2 g2Var2 = (g2) objR0;
                            int i252 = i13 >> 6;
                            h0Var2 = h0VarA0;
                            G(t2Var, g2Var2, g0Var3, eVar3, function115, function114, function113, function112, function111, h0Var2, (i13 & 8078) | (57344 & i252) | (458752 & i252) | (3670016 & i252) | (i252 & 29360128) | ((i22 << 24) & 234881024), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            map2 = mapZ;
                            kClass4 = kClass3;
                            g0Var4 = g0Var3;
                            eVar4 = eVar3;
                            function116 = function115;
                            function117 = function114;
                            function118 = function113;
                            function119 = function112;
                            function120 = function111;
                        }
                    }
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            eVar2 = eVar;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            i18 = i12 & 128;
            if (i18 == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i19 = i12 & 1024;
            if (i19 == 0) {
            }
            if ((i12 & 2048) == 0) {
            }
            i22 = i21;
            if ((i13 & 306783379) != 306783378) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        eVar2 = eVar;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        i18 = i12 & 128;
        if (i18 == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i19 = i12 & 1024;
        if (i19 == 0) {
        }
        if ((i12 & 2048) == 0) {
        }
        i22 = i21;
        if ((i13 & 306783379) != 306783378) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(t2 t2Var, String str, androidx.compose.ui.g0 g0Var, String str2, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        K(t2Var, str, g0Var, str2, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 N(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.r(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(t2 t2Var, String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        J(t2Var, str, g0Var, eVar, str2, function1, function12, function13, function14, function15, function16, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 P(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.p(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 Q(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.r(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(t2 t2Var, KClass kClass, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, KClass kClass2, Map map, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        L(t2Var, kClass, g0Var, eVar, kClass2, map, function1, function12, function13, function14, function15, function16, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 S(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.p(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 T(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.r(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(t2 t2Var, Object obj, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, KClass kClass, Map map, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        H(t2Var, obj, g0Var, eVar, kClass, map, function1, function12, function13, function14, function15, function16, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(t2 t2Var, g2 g2Var, androidx.compose.ui.g0 g0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        E(t2Var, g2Var, g0Var, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 W(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.p(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 X(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.p(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 Y(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.r(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(t2 t2Var, g2 g2Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        F(t2Var, g2Var, g0Var, eVar, function1, function12, function13, function14, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 a0(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.p(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 b0(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.r(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    public static Object c(androidx.navigation.p0 p0Var) {
        return p0Var.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(t2 t2Var, g2 g2Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        G(t2Var, g2Var, g0Var, eVar, function1, function12, function13, function14, function15, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final List<androidx.navigation.p0> d0(d9<? extends List<androidx.navigation.p0>> d9Var) {
        return (List) d9Var.getValue();
    }

    private static final float e0(b5 b5Var) {
        return b5Var.d();
    }

    private static final void f0(b5 b5Var, float f10) {
        b5Var.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g0(e5<Boolean> e5Var) {
        return ((Boolean) e5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 i0(t2 t2Var, androidx.lifecycle.o0 o0Var, s1 s1Var) {
        t2Var.Z0(o0Var);
        return new f();
    }

    private static final List<androidx.navigation.p0> j0(d9<? extends List<androidx.navigation.p0>> d9Var) {
        return (List) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 k0(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.r(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l0(d9 d9Var) {
        List list = (List) d9Var.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.g(((androidx.navigation.p0) obj).f().J(), "composable")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private static final List<androidx.navigation.p0> m0(d9<? extends List<androidx.navigation.p0>> d9Var) {
        return (List) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 n0(androidx.navigation.compose.e eVar, Function1 function1, Function1 function12, e5 e5Var, androidx.compose.animation.m mVar) {
        a2 a2VarF = ((androidx.navigation.p0) mVar.j()).f();
        Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
        e.b bVar = (e.b) a2VarF;
        androidx.compose.animation.n0 n0Var = null;
        if (((Boolean) eVar.t().getValue()).booleanValue() || g0(e5Var)) {
            Iterator it = a2.f58648f.e(bVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                androidx.compose.animation.n0 n0VarF0 = F0((a2) it.next(), mVar);
                if (n0VarF0 != null) {
                    n0Var = n0VarF0;
                    break;
                }
            }
            return n0Var == null ? (androidx.compose.animation.n0) function1.invoke(mVar) : n0Var;
        }
        Iterator it2 = a2.f58648f.e(bVar).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            androidx.compose.animation.n0 n0VarD0 = D0((a2) it2.next(), mVar);
            if (n0VarD0 != null) {
                n0Var = n0VarD0;
                break;
            }
        }
        return n0Var == null ? (androidx.compose.animation.n0) function12.invoke(mVar) : n0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.p0 o0(androidx.navigation.compose.e eVar, Function1 function1, Function1 function12, e5 e5Var, androidx.compose.animation.m mVar) {
        a2 a2VarF = ((androidx.navigation.p0) mVar.l()).f();
        Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
        e.b bVar = (e.b) a2VarF;
        androidx.compose.animation.p0 p0Var = null;
        if (((Boolean) eVar.t().getValue()).booleanValue() || g0(e5Var)) {
            Iterator it = a2.f58648f.e(bVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                androidx.compose.animation.p0 p0VarG0 = G0((a2) it.next(), mVar);
                if (p0VarG0 != null) {
                    p0Var = p0VarG0;
                    break;
                }
            }
            return p0Var == null ? (androidx.compose.animation.p0) function1.invoke(mVar) : p0Var;
        }
        Iterator it2 = a2.f58648f.e(bVar).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            androidx.compose.animation.p0 p0VarE0 = E0((a2) it2.next(), mVar);
            if (p0VarE0 != null) {
                p0Var = p0VarE0;
                break;
            }
        }
        return p0Var == null ? (androidx.compose.animation.p0) function12.invoke(mVar) : p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.l2 p0(Function1 function1, androidx.compose.animation.m mVar) {
        androidx.compose.animation.l2 l2VarH0;
        a2 a2VarF = ((androidx.navigation.p0) mVar.j()).f();
        Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
        Iterator it = a2.f58648f.e((e.b) a2VarF).iterator();
        while (true) {
            if (!it.hasNext()) {
                l2VarH0 = null;
                break;
            }
            l2VarH0 = H0((a2) it.next(), mVar);
            if (l2VarH0 != null) {
                break;
            }
        }
        if (l2VarH0 != null) {
            return l2VarH0;
        }
        if (function1 != null) {
            return (androidx.compose.animation.l2) function1.invoke(mVar);
        }
        return null;
    }

    private static final r1 q0(d9 d9Var, androidx.navigation.compose.e eVar, s1 s1Var) {
        return new g(d9Var, eVar);
    }

    public static r1 r(d9 d9Var, androidx.navigation.compose.e eVar, s1 s1Var) {
        return new g(d9Var, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(t2 t2Var, String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        I(t2Var, str, g0Var, eVar, str2, function1, function12, function13, function14, function15, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.f0 s0(androidx.collection.l2 l2Var, androidx.navigation.compose.e eVar, Function1 function1, Function1 function12, Function1 function13, d9 d9Var, e5 e5Var, androidx.compose.animation.m mVar) {
        float f10;
        if (!((List) d9Var.getValue()).contains(mVar.l())) {
            androidx.compose.animation.n0.f7419a.getClass();
            androidx.compose.animation.n0 n0VarA = androidx.compose.animation.n0.a();
            androidx.compose.animation.p0.f7554a.getClass();
            return androidx.compose.animation.i.f(n0VarA, androidx.compose.animation.p0.b());
        }
        String strH = ((androidx.navigation.p0) mVar.l()).h();
        int i10 = l2Var.i(strH);
        if (i10 >= 0) {
            f10 = l2Var.f6266c[i10];
        } else {
            l2Var.l0(strH, 0.0f);
            f10 = 0.0f;
        }
        if (!Intrinsics.g(((androidx.navigation.p0) mVar.j()).h(), ((androidx.navigation.p0) mVar.l()).h())) {
            f10 = (((Boolean) eVar.t().getValue()).booleanValue() || g0(e5Var)) ? f10 - 1.0f : f10 + 1.0f;
        }
        l2Var.l0(((androidx.navigation.p0) mVar.j()).h(), f10);
        return new androidx.compose.animation.f0((androidx.compose.animation.n0) function1.invoke(mVar), (androidx.compose.animation.p0) function12.invoke(mVar), f10, (androidx.compose.animation.l2) function13.invoke(mVar));
    }

    private static final Object t0(androidx.navigation.p0 p0Var) {
        return p0Var.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(t2 t2Var, g2 g2Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        G(t2Var, g2Var, g0Var, eVar, function1, function12, function13, function14, function15, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(t2 t2Var, g2 g2Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        G(t2Var, g2Var, g0Var, eVar, function1, function12, function13, function14, function15, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.n0 w0(androidx.compose.animation.m mVar) {
        return androidx.compose.animation.l0.p(androidx.compose.animation.core.o.t(700, 0, null, 6, null), 0.0f, 2, null);
    }

    public static final List x0(d9 d9Var) {
        return (List) d9Var.getValue();
    }

    public static final float y0(b5 b5Var) {
        return b5Var.d();
    }

    public static final void z0(b5 b5Var, float f10) {
        b5Var.A(f10);
    }
}