.class public final Landroidx/compose/material3/kh;
.super Ljava/lang/Object;
.source "IconButtonDefaults.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/kh$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIconButtonDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButtonDefaults.kt\nandroidx/compose/material3/IconButtonDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,916:1\n75#2:917\n75#2:918\n75#2:919\n75#2:921\n75#2:922\n75#2:923\n75#2:924\n75#2:925\n75#2:926\n75#2:927\n75#2:928\n75#2:929\n75#2:930\n1#3:920\n1282#4,6:931\n1282#4,6:937\n49#5:943\n49#5:944\n49#5:945\n49#5:947\n113#6:946\n*S KotlinDebug\n*F\n+ 1 IconButtonDefaults.kt\nandroidx/compose/material3/IconButtonDefaults\n*L\n44#1:917\n74#1:918\n80#1:919\n166#1:921\n197#1:922\n205#1:923\n515#1:924\n543#1:925\n549#1:926\n638#1:927\n669#1:928\n677#1:929\n820#1:930\n827#1:931,6\n845#1:937,6\n871#1:943\n874#1:944\n877#1:945\n881#1:947\n878#1:946\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008 \n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J7\u0010\u000c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0006J7\u0010\u0013\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\rJ\u0013\u0010\u0014\u001a\u00020\u0004*\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018JK\u0010\u001b\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u0016*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010\u0018JK\u0010 \u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008 \u0010\u001cJ\u0013\u0010!\u001a\u00020\u0016*\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008#\u0010\u0006J7\u0010$\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008$\u0010\rJ\u000f\u0010%\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008%\u0010\u0018JK\u0010&\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008&\u0010\u001cJ\u000f\u0010\'\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\'\u0010\u0006J7\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008(\u0010\rJ\u000f\u0010)\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u0008)\u0010\u0018JK\u0010*\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008*\u0010\u001cJ\u000f\u0010+\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008+\u0010\u0006J7\u0010,\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008,\u0010\rJ\u001b\u0010-\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008-\u0010\u0011J\u000f\u0010.\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008.\u0010\u0006J7\u0010/\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008/\u0010\rJ\u0013\u00100\u001a\u00020\u0004*\u00020\u000eH\u0000\u00a2\u0006\u0004\u00080\u0010\u0015J\u000f\u00101\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u00081\u0010\u0018JK\u00102\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u00082\u0010\u001cJ\u001b\u00103\u001a\u00020\u0016*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u00083\u0010\u001eJ\u000f\u00104\u001a\u00020\u0016H\u0007\u00a2\u0006\u0004\u00084\u0010\u0018JK\u00105\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u00085\u0010\u001cJ\u0013\u00106\u001a\u00020\u0016*\u00020\u000eH\u0000\u00a2\u0006\u0004\u00086\u0010\"J!\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0007\u00a2\u0006\u0004\u0008;\u0010<J!\u0010=\u001a\u0004\u0018\u00010:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0007\u00a2\u0006\u0004\u0008=\u0010<J\u0017\u0010>\u001a\u00020:2\u0006\u00108\u001a\u000207H\u0007\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020:2\u0006\u00108\u001a\u000207H\u0007\u00a2\u0006\u0004\u0008@\u0010?J\u0019\u0010D\u001a\u00020C2\u0008\u0008\u0002\u0010B\u001a\u00020AH\u0000\u00a2\u0006\u0004\u0008D\u0010ER\u0018\u0010G\u001a\u00020\u0004*\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010\u0015R\u0018\u0010I\u001a\u00020\u0016*\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010\"R\u0018\u0010K\u001a\u00020\u0004*\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010\u0015R\u0018\u0010M\u001a\u00020\u0016*\u00020\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010\"R\u0011\u0010Q\u001a\u00020N8G\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010PR\u0011\u0010S\u001a\u00020N8G\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010PR\u0011\u0010U\u001a\u00020N8G\u00a2\u0006\u0006\u001a\u0004\u0008T\u0010P\u00a8\u0006V"
    }
    d2 = {
        "Landroidx/compose/material3/kh;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/jh;",
        "x",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "disabledContainerColor",
        "disabledContentColor",
        "y",
        "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;",
        "Landroidx/compose/material3/o6;",
        "localContentColor",
        "a",
        "(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;",
        "z",
        "A",
        "b",
        "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;",
        "Landroidx/compose/material3/oi;",
        "B",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;",
        "checkedContainerColor",
        "checkedContentColor",
        "C",
        "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;",
        "c",
        "(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;",
        "D",
        "E",
        "d",
        "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;",
        "i",
        "j",
        "k",
        "l",
        "m",
        "n",
        "o",
        "p",
        "G",
        "H",
        "e",
        "J",
        "K",
        "f",
        "M",
        "N",
        "g",
        "P",
        "Q",
        "h",
        "",
        "enabled",
        "checked",
        "Landroidx/compose/foundation/l1;",
        "L",
        "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;",
        "O",
        "F",
        "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;",
        "I",
        "Landroidx/compose/material3/kh$a;",
        "widthOption",
        "Landroidx/compose/ui/unit/m;",
        "R",
        "(I)J",
        "q",
        "defaultFilledIconButtonColors",
        "r",
        "defaultFilledIconToggleButtonColors",
        "s",
        "defaultFilledTonalIconButtonColors",
        "t",
        "defaultFilledTonalIconToggleButtonColors",
        "Landroidx/compose/ui/graphics/j5;",
        "w",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "standardShape",
        "u",
        "filledShape",
        "v",
        "outlinedShape",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nIconButtonDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButtonDefaults.kt\nandroidx/compose/material3/IconButtonDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,916:1\n75#2:917\n75#2:918\n75#2:919\n75#2:921\n75#2:922\n75#2:923\n75#2:924\n75#2:925\n75#2:926\n75#2:927\n75#2:928\n75#2:929\n75#2:930\n1#3:920\n1282#4,6:931\n1282#4,6:937\n49#5:943\n49#5:944\n49#5:945\n49#5:947\n113#6:946\n*S KotlinDebug\n*F\n+ 1 IconButtonDefaults.kt\nandroidx/compose/material3/IconButtonDefaults\n*L\n44#1:917\n74#1:918\n80#1:919\n166#1:921\n197#1:922\n205#1:923\n515#1:924\n543#1:925\n549#1:926\n638#1:927\n669#1:928\n677#1:929\n820#1:930\n827#1:931,6\n845#1:937,6\n871#1:943\n874#1:944\n877#1:945\n881#1:947\n878#1:946\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/kh;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/kh;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/kh;->a:Landroidx/compose/material3/kh;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static S(Landroidx/compose/material3/kh;IILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/material3/kh$a;->b:Landroidx/compose/material3/kh$a$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/material3/kh$a;->b()I

    .line 13
    move-result p1

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->R(I)J

    .line 17
    move-result-wide p0

    .line 18
    return-wide p0
.end method


# virtual methods
.method public final A(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;
    .locals 10
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    and-int/lit8 v0, p11, 0x2

    .line 16
    if-eqz v0, :cond_1

    .line 18
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 26
    move-result-wide v0

    .line 27
    move-wide v2, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-wide v2, p3

    .line 30
    :goto_0
    and-int/lit8 v0, p11, 0x4

    .line 32
    if-eqz v0, :cond_2

    .line 34
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 42
    move-result-wide v0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-wide v0, p5

    .line 45
    :goto_1
    and-int/lit8 v4, p11, 0x8

    .line 47
    if-eqz v4, :cond_3

    .line 49
    sget-object v4, Lc0/u2;->a:Lc0/u2;

    .line 51
    invoke-virtual {v4}, Lc0/u2;->c()F

    .line 54
    move-result v4

    .line 55
    const/16 v8, 0xe

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 64
    move-result-wide v4

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    move-wide/from16 v4, p7

    .line 68
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_4

    .line 74
    const/4 v6, -0x1

    .line 75
    const-string v7, "androidx.compose.material3.IconButtonDefaults.iconButtonVibrantColors (IconButtonDefaults.kt:132)"

    .line 77
    const v8, 0x3dc6d375

    .line 80
    move/from16 v9, p10

    .line 82
    invoke-static {v8, v9, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 85
    :cond_4
    sget-object v6, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 87
    const/4 v7, 0x6

    .line 88
    move-object/from16 v8, p9

    .line 90
    invoke-virtual {v6, v8, v7}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {p0, v6}, Landroidx/compose/material3/kh;->b(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 97
    move-result-object v6

    .line 98
    move-wide p4, p1

    .line 99
    move-wide/from16 p8, v0

    .line 101
    move-wide/from16 p6, v2

    .line 103
    move-wide/from16 p10, v4

    .line 105
    move-object p3, v6

    .line 106
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/jh;->c(JJJJ)Landroidx/compose/material3/jh;

    .line 109
    move-result-object p1

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_5

    .line 116
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 119
    :cond_5
    return-object p1
.end method

.method public final B(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;
    .locals 17
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    const v1, -0x50cf6eaf

    .line 6
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    const/4 v2, -0x1

    .line 16
    const-string v3, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButtonDefaults.kt:164)"

    .line 18
    move/from16 v4, p2

    .line 20
    invoke-static {v1, v4, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 23
    :cond_0
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 36
    move-result-wide v2

    .line 37
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 39
    const/4 v4, 0x6

    .line 40
    invoke-virtual {v1, v0, v4}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 43
    move-result-object v1

    .line 44
    move-object/from16 v10, p0

    .line 46
    invoke-virtual {v10, v1, v2, v3}, Landroidx/compose/material3/kh;->c(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Landroidx/compose/material3/oi;->h()J

    .line 53
    move-result-wide v4

    .line 54
    invoke-static {v4, v5, v2, v3}, Lkotlin/ULong;->o(JJ)Z

    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_2

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_1

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 69
    :cond_1
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 72
    return-object v1

    .line 73
    :cond_2
    sget-object v4, Lc0/u2;->a:Lc0/u2;

    .line 75
    invoke-virtual {v4}, Lc0/u2;->c()F

    .line 78
    move-result v4

    .line 79
    const/4 v6, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    const/16 v8, 0xe

    .line 84
    const/4 v9, 0x0

    .line 85
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 88
    move-result-wide v4

    .line 89
    const-wide/16 v11, 0x0

    .line 91
    const-wide/16 v13, 0x0

    .line 93
    move-wide v9, v4

    .line 94
    move-wide v5, v2

    .line 95
    const-wide/16 v3, 0x0

    .line 97
    const-wide/16 v7, 0x0

    .line 99
    const/16 v15, 0x35

    .line 101
    const/16 v16, 0x0

    .line 103
    move-object v2, v1

    .line 104
    invoke-static/range {v2 .. v16}, Landroidx/compose/material3/oi;->d(Landroidx/compose/material3/oi;JJJJJJILjava/lang/Object;)Landroidx/compose/material3/oi;

    .line 107
    move-result-object v1

    .line 108
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_3

    .line 114
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 117
    :cond_3
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 120
    return-object v1
.end method

.method public final C(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;
    .locals 18
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    and-int/lit8 v1, p15, 0x1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 15
    move-result-wide v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide/from16 v1, p1

    .line 19
    :goto_0
    and-int/lit8 v3, p15, 0x2

    .line 21
    if-eqz v3, :cond_1

    .line 23
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v0, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Landroidx/compose/ui/graphics/h2;

    .line 33
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 36
    move-result-wide v3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-wide/from16 v3, p3

    .line 40
    :goto_1
    and-int/lit8 v5, p15, 0x4

    .line 42
    if-eqz v5, :cond_2

    .line 44
    sget-object v5, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 46
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 52
    move-result-wide v5

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move-wide/from16 v5, p5

    .line 56
    :goto_2
    and-int/lit8 v7, p15, 0x8

    .line 58
    if-eqz v7, :cond_3

    .line 60
    sget-object v7, Lc0/u2;->a:Lc0/u2;

    .line 62
    invoke-virtual {v7}, Lc0/u2;->c()F

    .line 65
    move-result v7

    .line 66
    const/16 v8, 0xe

    .line 68
    const/4 v9, 0x0

    .line 69
    const/4 v10, 0x0

    .line 70
    const/4 v11, 0x0

    .line 71
    const/4 v12, 0x0

    .line 72
    move-wide/from16 p1, v3

    .line 74
    move/from16 p3, v7

    .line 76
    move/from16 p7, v8

    .line 78
    move-object/from16 p8, v9

    .line 80
    move/from16 p4, v10

    .line 82
    move/from16 p5, v11

    .line 84
    move/from16 p6, v12

    .line 86
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 89
    move-result-wide v3

    .line 90
    move-wide/from16 v7, p1

    .line 92
    goto :goto_3

    .line 93
    :cond_3
    move-wide v7, v3

    .line 94
    move-wide/from16 v3, p7

    .line 96
    :goto_3
    and-int/lit8 v9, p15, 0x10

    .line 98
    if-eqz v9, :cond_4

    .line 100
    sget-object v9, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 102
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 108
    move-result-wide v9

    .line 109
    goto :goto_4

    .line 110
    :cond_4
    move-wide/from16 v9, p9

    .line 112
    :goto_4
    and-int/lit8 v11, p15, 0x20

    .line 114
    if-eqz v11, :cond_5

    .line 116
    sget-object v11, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 118
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 124
    move-result-wide v11

    .line 125
    goto :goto_5

    .line 126
    :cond_5
    move-wide/from16 v11, p11

    .line 128
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 131
    move-result v13

    .line 132
    if-eqz v13, :cond_6

    .line 134
    const/4 v13, -0x1

    .line 135
    const-string v14, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButtonDefaults.kt:203)"

    .line 137
    const v15, 0x53921491

    .line 140
    move-wide/from16 v16, v1

    .line 142
    move/from16 v1, p14

    .line 144
    invoke-static {v15, v1, v13, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 147
    goto :goto_6

    .line 148
    :cond_6
    move-wide/from16 v16, v1

    .line 150
    :goto_6
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 152
    const/4 v2, 0x6

    .line 153
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 156
    move-result-object v1

    .line 157
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 160
    move-result-object v2

    .line 161
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 164
    move-result-object v0

    .line 165
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 167
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 170
    move-result-wide v13

    .line 171
    move-object/from16 v0, p0

    .line 173
    invoke-virtual {v0, v1, v13, v14}, Landroidx/compose/material3/kh;->c(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;

    .line 176
    move-result-object v1

    .line 177
    move-object/from16 p1, v1

    .line 179
    move-wide/from16 p8, v3

    .line 181
    move-wide/from16 p6, v5

    .line 183
    move-wide/from16 p4, v7

    .line 185
    move-wide/from16 p10, v9

    .line 187
    move-wide/from16 p12, v11

    .line 189
    move-wide/from16 p2, v16

    .line 191
    invoke-virtual/range {p1 .. p13}, Landroidx/compose/material3/oi;->c(JJJJJJ)Landroidx/compose/material3/oi;

    .line 194
    move-result-object v1

    .line 195
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 198
    move-result v2

    .line 199
    if-eqz v2, :cond_7

    .line 201
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 204
    :cond_7
    return-object v1
.end method

.method public final D(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonVibrantColors (IconButtonDefaults.kt:241)"

    .line 10
    const v2, 0x689b3127

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->d(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final E(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;
    .locals 16
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p15, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-wide/from16 v0, p1

    .line 17
    :goto_0
    and-int/lit8 v2, p15, 0x2

    .line 19
    if-eqz v2, :cond_1

    .line 21
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 23
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 29
    move-result-wide v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-wide/from16 v2, p3

    .line 33
    :goto_1
    and-int/lit8 v4, p15, 0x4

    .line 35
    if-eqz v4, :cond_2

    .line 37
    sget-object v4, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 39
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 45
    move-result-wide v4

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move-wide/from16 v4, p5

    .line 49
    :goto_2
    and-int/lit8 v6, p15, 0x8

    .line 51
    if-eqz v6, :cond_3

    .line 53
    sget-object v6, Lc0/u2;->a:Lc0/u2;

    .line 55
    invoke-virtual {v6}, Lc0/u2;->c()F

    .line 58
    move-result v6

    .line 59
    const/16 v7, 0xe

    .line 61
    const/4 v8, 0x0

    .line 62
    const/4 v9, 0x0

    .line 63
    const/4 v10, 0x0

    .line 64
    const/4 v11, 0x0

    .line 65
    move-wide/from16 p1, v2

    .line 67
    move/from16 p3, v6

    .line 69
    move/from16 p7, v7

    .line 71
    move-object/from16 p8, v8

    .line 73
    move/from16 p4, v9

    .line 75
    move/from16 p5, v10

    .line 77
    move/from16 p6, v11

    .line 79
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 82
    move-result-wide v2

    .line 83
    move-wide/from16 v6, p1

    .line 85
    goto :goto_3

    .line 86
    :cond_3
    move-wide v6, v2

    .line 87
    move-wide/from16 v2, p7

    .line 89
    :goto_3
    and-int/lit8 v8, p15, 0x10

    .line 91
    if-eqz v8, :cond_4

    .line 93
    sget-object v8, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 95
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 101
    move-result-wide v8

    .line 102
    goto :goto_4

    .line 103
    :cond_4
    move-wide/from16 v8, p9

    .line 105
    :goto_4
    and-int/lit8 v10, p15, 0x20

    .line 107
    if-eqz v10, :cond_5

    .line 109
    sget-object v10, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 111
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 117
    move-result-wide v10

    .line 118
    goto :goto_5

    .line 119
    :cond_5
    move-wide/from16 v10, p11

    .line 121
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 124
    move-result v12

    .line 125
    if-eqz v12, :cond_6

    .line 127
    const/4 v12, -0x1

    .line 128
    const-string v13, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonVibrantColors (IconButtonDefaults.kt:267)"

    .line 130
    const v14, -0x3d3bcb05

    .line 133
    move/from16 v15, p14

    .line 135
    invoke-static {v14, v15, v12, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 138
    :cond_6
    sget-object v12, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 140
    const/4 v13, 0x6

    .line 141
    move-object/from16 v14, p13

    .line 143
    invoke-virtual {v12, v14, v13}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 146
    move-result-object v12

    .line 147
    move-object/from16 v13, p0

    .line 149
    invoke-virtual {v13, v12}, Landroidx/compose/material3/kh;->d(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 152
    move-result-object v12

    .line 153
    move-wide/from16 p2, v0

    .line 155
    move-wide/from16 p8, v2

    .line 157
    move-wide/from16 p6, v4

    .line 159
    move-wide/from16 p4, v6

    .line 161
    move-wide/from16 p10, v8

    .line 163
    move-wide/from16 p12, v10

    .line 165
    move-object/from16 p1, v12

    .line 167
    invoke-virtual/range {p1 .. p13}, Landroidx/compose/material3/oi;->c(JJJJJJ)Landroidx/compose/material3/oi;

    .line 170
    move-result-object v0

    .line 171
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_7

    .line 177
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 180
    :cond_7
    return-object v0
.end method

.method public final F(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;
    .locals 8
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonBorder (IconButtonDefaults.kt:818)"

    .line 9
    const v1, -0x4bbc6f68

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p3

    .line 20
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p3

    .line 24
    check-cast p3, Landroidx/compose/ui/graphics/h2;

    .line 26
    invoke-virtual {p3}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 29
    move-result-wide v0

    .line 30
    if-eqz p1, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object p1, Lc0/w1;->a:Lc0/w1;

    .line 35
    invoke-virtual {p1}, Lc0/w1;->c()F

    .line 38
    move-result v2

    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/16 v6, 0xe

    .line 44
    const/4 v7, 0x0

    .line 45
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 48
    move-result-wide v0

    .line 49
    :goto_0
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 52
    move-result p1

    .line 53
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 56
    move-result-object p3

    .line 57
    if-nez p1, :cond_2

    .line 59
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 61
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    if-ne p3, p1, :cond_3

    .line 67
    :cond_2
    sget-object p1, Lc0/n2;->a:Lc0/n2;

    .line 69
    invoke-virtual {p1}, Lc0/n2;->i()F

    .line 72
    move-result p1

    .line 73
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/m1;->a(FJ)Landroidx/compose/foundation/l1;

    .line 76
    move-result-object p3

    .line 77
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 80
    :cond_3
    check-cast p3, Landroidx/compose/foundation/l1;

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_4

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 91
    :cond_4
    return-object p3
.end method

.method public final G(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;
    .locals 13
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, 0x5eda9877

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButtonDefaults.kt:513)"

    .line 16
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Landroidx/compose/ui/graphics/h2;

    .line 29
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 32
    move-result-wide v0

    .line 33
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 35
    const/4 v2, 0x6

    .line 36
    invoke-virtual {p2, p1, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p0, p2, v0, v1}, Landroidx/compose/material3/kh;->e(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;

    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Landroidx/compose/material3/jh;->f()J

    .line 47
    move-result-wide v2

    .line 48
    invoke-static {v2, v3, v0, v1}, Lkotlin/ULong;->o(JJ)Z

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_2

    .line 54
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 63
    :cond_1
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 66
    return-object p2

    .line 67
    :cond_2
    sget-object v2, Lc0/w1;->a:Lc0/w1;

    .line 69
    invoke-virtual {v2}, Lc0/w1;->c()F

    .line 72
    move-result v2

    .line 73
    const/4 v4, 0x0

    .line 74
    const/4 v5, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    const/16 v6, 0xe

    .line 78
    const/4 v7, 0x0

    .line 79
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 82
    move-result-wide v7

    .line 83
    const-wide/16 v2, 0x0

    .line 85
    const-wide/16 v5, 0x0

    .line 87
    const/4 v9, 0x5

    .line 88
    const/4 v10, 0x0

    .line 89
    move-wide v11, v2

    .line 90
    move-wide v3, v0

    .line 91
    move-wide v1, v11

    .line 92
    move-object v0, p2

    .line 93
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/jh;->d(Landroidx/compose/material3/jh;JJJJILjava/lang/Object;)Landroidx/compose/material3/jh;

    .line 96
    move-result-object p2

    .line 97
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_3

    .line 103
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 106
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 109
    return-object p2
.end method

.method public final H(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;
    .locals 11
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p9

    .line 3
    and-int/lit8 v1, p11, 0x1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 15
    move-result-wide p1

    .line 16
    :cond_0
    and-int/lit8 v1, p11, 0x2

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 33
    move-result-wide v1

    .line 34
    move-wide v3, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-wide v3, p3

    .line 37
    :goto_0
    and-int/lit8 v1, p11, 0x4

    .line 39
    if-eqz v1, :cond_2

    .line 41
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 49
    move-result-wide v1

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-wide/from16 v1, p5

    .line 53
    :goto_1
    and-int/lit8 v5, p11, 0x8

    .line 55
    if-eqz v5, :cond_3

    .line 57
    sget-object v5, Lc0/w1;->a:Lc0/w1;

    .line 59
    invoke-virtual {v5}, Lc0/w1;->c()F

    .line 62
    move-result v5

    .line 63
    const/16 v9, 0xe

    .line 65
    const/4 v10, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v8, 0x0

    .line 69
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v5

    .line 73
    goto :goto_2

    .line 74
    :cond_3
    move-wide/from16 v5, p7

    .line 76
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_4

    .line 82
    const/4 v7, -0x1

    .line 83
    const-string v8, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButtonDefaults.kt:547)"

    .line 85
    const v9, -0x4fa076db

    .line 88
    move/from16 v10, p10

    .line 90
    invoke-static {v9, v10, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 93
    :cond_4
    sget-object v7, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 95
    const/4 v8, 0x6

    .line 96
    invoke-virtual {v7, v0, v8}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 99
    move-result-object v7

    .line 100
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 103
    move-result-object v8

    .line 104
    invoke-interface {v0, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 110
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 113
    move-result-wide v8

    .line 114
    invoke-virtual {p0, v7, v8, v9}, Landroidx/compose/material3/kh;->e(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;

    .line 117
    move-result-object v0

    .line 118
    move-wide p4, p1

    .line 119
    move-object p3, v0

    .line 120
    move-wide/from16 p8, v1

    .line 122
    move-wide/from16 p6, v3

    .line 124
    move-wide/from16 p10, v5

    .line 126
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/jh;->c(JJJJ)Landroidx/compose/material3/jh;

    .line 129
    move-result-object p1

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 133
    move-result p2

    .line 134
    if-eqz p2, :cond_5

    .line 136
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 139
    :cond_5
    return-object p1
.end method

.method public final I(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;
    .locals 10
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantBorder (IconButtonDefaults.kt:836)"

    .line 9
    const v1, -0x7f89abda

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p3, Lc0/w1;->a:Lc0/w1;

    .line 18
    invoke-virtual {p3}, Lc0/w1;->g()Lc0/u;

    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x6

    .line 23
    invoke-static {v0, p2, v1}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide v2

    .line 27
    if-eqz p1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p3}, Lc0/w1;->c()F

    .line 33
    move-result v4

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/16 v8, 0xe

    .line 39
    const/4 v9, 0x0

    .line 40
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 43
    move-result-wide v2

    .line 44
    :goto_0
    invoke-interface {p2, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 47
    move-result p1

    .line 48
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 51
    move-result-object p3

    .line 52
    if-nez p1, :cond_2

    .line 54
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 56
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 59
    move-result-object p1

    .line 60
    if-ne p3, p1, :cond_3

    .line 62
    :cond_2
    sget-object p1, Lc0/n2;->a:Lc0/n2;

    .line 64
    invoke-virtual {p1}, Lc0/n2;->i()F

    .line 67
    move-result p1

    .line 68
    invoke-static {p1, v2, v3}, Landroidx/compose/foundation/m1;->a(FJ)Landroidx/compose/foundation/l1;

    .line 71
    move-result-object p3

    .line 72
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 75
    :cond_3
    check-cast p3, Landroidx/compose/foundation/l1;

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_4

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 86
    :cond_4
    return-object p3
.end method

.method public final J(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantColors (IconButtonDefaults.kt:581)"

    .line 10
    const v2, -0x359cd057

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->f(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final K(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;
    .locals 10
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    and-int/lit8 v0, p11, 0x2

    .line 16
    if-eqz v0, :cond_1

    .line 18
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 26
    move-result-wide v0

    .line 27
    move-wide v2, v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-wide v2, p3

    .line 30
    :goto_0
    and-int/lit8 v0, p11, 0x4

    .line 32
    if-eqz v0, :cond_2

    .line 34
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 42
    move-result-wide v0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-wide v0, p5

    .line 45
    :goto_1
    and-int/lit8 v4, p11, 0x8

    .line 47
    if-eqz v4, :cond_3

    .line 49
    sget-object v4, Lc0/w1;->a:Lc0/w1;

    .line 51
    invoke-virtual {v4}, Lc0/w1;->c()F

    .line 54
    move-result v4

    .line 55
    const/16 v8, 0xe

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 64
    move-result-wide v4

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    move-wide/from16 v4, p7

    .line 68
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_4

    .line 74
    const/4 v6, -0x1

    .line 75
    const-string v7, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonVibrantColors (IconButtonDefaults.kt:603)"

    .line 77
    const v8, -0x1095064d

    .line 80
    move/from16 v9, p10

    .line 82
    invoke-static {v8, v9, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 85
    :cond_4
    sget-object v6, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 87
    const/4 v7, 0x6

    .line 88
    move-object/from16 v8, p9

    .line 90
    invoke-virtual {v6, v8, v7}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {p0, v6}, Landroidx/compose/material3/kh;->f(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 97
    move-result-object v6

    .line 98
    move-wide p4, p1

    .line 99
    move-wide/from16 p8, v0

    .line 101
    move-wide/from16 p6, v2

    .line 103
    move-wide/from16 p10, v4

    .line 105
    move-object p3, v6

    .line 106
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/jh;->c(JJJJ)Landroidx/compose/material3/jh;

    .line 109
    move-result-object p1

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_5

    .line 116
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 119
    :cond_5
    return-object p1
.end method

.method public final L(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;
    .locals 3
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const v0, 0x733ddaa8

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonBorder (IconButtonDefaults.kt:786)"

    .line 16
    invoke-static {v0, p4, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    if-eqz p2, :cond_2

    .line 21
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 30
    :cond_1
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 33
    const/4 p1, 0x0

    .line 34
    return-object p1

    .line 35
    :cond_2
    and-int/lit8 p2, p4, 0xe

    .line 37
    shr-int/lit8 p4, p4, 0x3

    .line 39
    and-int/lit8 p4, p4, 0x70

    .line 41
    or-int/2addr p2, p4

    .line 42
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/material3/kh;->F(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_3

    .line 52
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 55
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 58
    return-object p1
.end method

.method public final M(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;
    .locals 17
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    const v1, -0x31bb94f1

    .line 6
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    const/4 v2, -0x1

    .line 16
    const-string v3, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButtonDefaults.kt:636)"

    .line 18
    move/from16 v4, p2

    .line 20
    invoke-static {v1, v4, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 23
    :cond_0
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 36
    move-result-wide v2

    .line 37
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 39
    const/4 v4, 0x6

    .line 40
    invoke-virtual {v1, v0, v4}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 43
    move-result-object v1

    .line 44
    move-object/from16 v10, p0

    .line 46
    invoke-virtual {v10, v1, v2, v3}, Landroidx/compose/material3/kh;->g(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Landroidx/compose/material3/oi;->h()J

    .line 53
    move-result-wide v4

    .line 54
    invoke-static {v4, v5, v2, v3}, Lkotlin/ULong;->o(JJ)Z

    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_2

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_1

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 69
    :cond_1
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 72
    return-object v1

    .line 73
    :cond_2
    sget-object v4, Lc0/w1;->a:Lc0/w1;

    .line 75
    invoke-virtual {v4}, Lc0/w1;->c()F

    .line 78
    move-result v4

    .line 79
    const/4 v6, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    const/16 v8, 0xe

    .line 84
    const/4 v9, 0x0

    .line 85
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 88
    move-result-wide v4

    .line 89
    const-wide/16 v11, 0x0

    .line 91
    const-wide/16 v13, 0x0

    .line 93
    move-wide v9, v4

    .line 94
    move-wide v5, v2

    .line 95
    const-wide/16 v3, 0x0

    .line 97
    const-wide/16 v7, 0x0

    .line 99
    const/16 v15, 0x35

    .line 101
    const/16 v16, 0x0

    .line 103
    move-object v2, v1

    .line 104
    invoke-static/range {v2 .. v16}, Landroidx/compose/material3/oi;->d(Landroidx/compose/material3/oi;JJJJJJILjava/lang/Object;)Landroidx/compose/material3/oi;

    .line 107
    move-result-object v1

    .line 108
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_3

    .line 114
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 117
    :cond_3
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 120
    return-object v1
.end method

.method public final N(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;
    .locals 18
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    move/from16 v1, p14

    .line 5
    and-int/lit8 v2, p15, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 17
    move-result-wide v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v2, p1

    .line 21
    :goto_0
    and-int/lit8 v4, p15, 0x2

    .line 23
    if-eqz v4, :cond_1

    .line 25
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 28
    move-result-object v4

    .line 29
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Landroidx/compose/ui/graphics/h2;

    .line 35
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 38
    move-result-wide v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-wide/from16 v4, p3

    .line 42
    :goto_1
    and-int/lit8 v6, p15, 0x4

    .line 44
    if-eqz v6, :cond_2

    .line 46
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 48
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 54
    move-result-wide v6

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    move-wide/from16 v6, p5

    .line 58
    :goto_2
    and-int/lit8 v8, p15, 0x8

    .line 60
    if-eqz v8, :cond_3

    .line 62
    sget-object v8, Lc0/w1;->a:Lc0/w1;

    .line 64
    invoke-virtual {v8}, Lc0/w1;->c()F

    .line 67
    move-result v8

    .line 68
    const/16 v9, 0xe

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v11, 0x0

    .line 72
    const/4 v12, 0x0

    .line 73
    const/4 v13, 0x0

    .line 74
    move-wide/from16 p1, v4

    .line 76
    move/from16 p3, v8

    .line 78
    move/from16 p7, v9

    .line 80
    move-object/from16 p8, v10

    .line 82
    move/from16 p4, v11

    .line 84
    move/from16 p5, v12

    .line 86
    move/from16 p6, v13

    .line 88
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 91
    move-result-wide v4

    .line 92
    move-wide/from16 v8, p1

    .line 94
    goto :goto_3

    .line 95
    :cond_3
    move-wide v8, v4

    .line 96
    move-wide/from16 v4, p7

    .line 98
    :goto_3
    and-int/lit8 v10, p15, 0x10

    .line 100
    if-eqz v10, :cond_4

    .line 102
    sget-object v10, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 104
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 110
    move-result-wide v10

    .line 111
    goto :goto_4

    .line 112
    :cond_4
    move-wide/from16 v10, p9

    .line 114
    :goto_4
    and-int/lit8 v12, p15, 0x20

    .line 116
    if-eqz v12, :cond_5

    .line 118
    shr-int/lit8 v12, v1, 0xc

    .line 120
    and-int/lit8 v12, v12, 0xe

    .line 122
    invoke-static {v10, v11, v0, v12}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 125
    move-result-wide v12

    .line 126
    goto :goto_5

    .line 127
    :cond_5
    move-wide/from16 v12, p11

    .line 129
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 132
    move-result v14

    .line 133
    if-eqz v14, :cond_6

    .line 135
    const/4 v14, -0x1

    .line 136
    const-string v15, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButtonDefaults.kt:675)"

    .line 138
    move-wide/from16 v16, v2

    .line 140
    const v2, -0x1eac8ded

    .line 143
    invoke-static {v2, v1, v14, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 146
    goto :goto_6

    .line 147
    :cond_6
    move-wide/from16 v16, v2

    .line 149
    :goto_6
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 151
    const/4 v2, 0x6

    .line 152
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 155
    move-result-object v1

    .line 156
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 159
    move-result-object v2

    .line 160
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 163
    move-result-object v0

    .line 164
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 166
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 169
    move-result-wide v2

    .line 170
    move-object/from16 v0, p0

    .line 172
    invoke-virtual {v0, v1, v2, v3}, Landroidx/compose/material3/kh;->g(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;

    .line 175
    move-result-object v1

    .line 176
    move-object/from16 p1, v1

    .line 178
    move-wide/from16 p8, v4

    .line 180
    move-wide/from16 p6, v6

    .line 182
    move-wide/from16 p4, v8

    .line 184
    move-wide/from16 p10, v10

    .line 186
    move-wide/from16 p12, v12

    .line 188
    move-wide/from16 p2, v16

    .line 190
    invoke-virtual/range {p1 .. p13}, Landroidx/compose/material3/oi;->c(JJJJJJ)Landroidx/compose/material3/oi;

    .line 193
    move-result-object v1

    .line 194
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_7

    .line 200
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 203
    :cond_7
    return-object v1
.end method

.method public final O(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;
    .locals 3
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const v0, 0x177c504e

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantBorder (IconButtonDefaults.kt:801)"

    .line 16
    invoke-static {v0, p4, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    if-eqz p2, :cond_2

    .line 21
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 30
    :cond_1
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 33
    const/4 p1, 0x0

    .line 34
    return-object p1

    .line 35
    :cond_2
    and-int/lit8 p2, p4, 0xe

    .line 37
    shr-int/lit8 p4, p4, 0x3

    .line 39
    and-int/lit8 p4, p4, 0x70

    .line 41
    or-int/2addr p2, p4

    .line 42
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/material3/kh;->I(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_3

    .line 52
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 55
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 58
    return-object p1
.end method

.method public final P(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantColors (IconButtonDefaults.kt:719)"

    .line 10
    const v2, -0x49af7a57

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->h(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final Q(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;
    .locals 18
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    move/from16 v1, p14

    .line 5
    and-int/lit8 v2, p15, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 17
    move-result-wide v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v2, p1

    .line 21
    :goto_0
    and-int/lit8 v4, p15, 0x2

    .line 23
    if-eqz v4, :cond_1

    .line 25
    sget-object v4, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 27
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 33
    move-result-wide v4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-wide/from16 v4, p3

    .line 37
    :goto_1
    and-int/lit8 v6, p15, 0x4

    .line 39
    if-eqz v6, :cond_2

    .line 41
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 43
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 49
    move-result-wide v6

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-wide/from16 v6, p5

    .line 53
    :goto_2
    and-int/lit8 v8, p15, 0x8

    .line 55
    if-eqz v8, :cond_3

    .line 57
    sget-object v8, Lc0/w1;->a:Lc0/w1;

    .line 59
    invoke-virtual {v8}, Lc0/w1;->c()F

    .line 62
    move-result v8

    .line 63
    const/16 v9, 0xe

    .line 65
    const/4 v10, 0x0

    .line 66
    const/4 v11, 0x0

    .line 67
    const/4 v12, 0x0

    .line 68
    const/4 v13, 0x0

    .line 69
    move-wide/from16 p1, v4

    .line 71
    move/from16 p3, v8

    .line 73
    move/from16 p7, v9

    .line 75
    move-object/from16 p8, v10

    .line 77
    move/from16 p4, v11

    .line 79
    move/from16 p5, v12

    .line 81
    move/from16 p6, v13

    .line 83
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 86
    move-result-wide v4

    .line 87
    move-wide/from16 v8, p1

    .line 89
    goto :goto_3

    .line 90
    :cond_3
    move-wide v8, v4

    .line 91
    move-wide/from16 v4, p7

    .line 93
    :goto_3
    and-int/lit8 v10, p15, 0x10

    .line 95
    if-eqz v10, :cond_4

    .line 97
    sget-object v10, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 99
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 105
    move-result-wide v10

    .line 106
    goto :goto_4

    .line 107
    :cond_4
    move-wide/from16 v10, p9

    .line 109
    :goto_4
    and-int/lit8 v12, p15, 0x20

    .line 111
    if-eqz v12, :cond_5

    .line 113
    shr-int/lit8 v12, v1, 0xc

    .line 115
    and-int/lit8 v12, v12, 0xe

    .line 117
    invoke-static {v10, v11, v0, v12}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 120
    move-result-wide v12

    .line 121
    goto :goto_5

    .line 122
    :cond_5
    move-wide/from16 v12, p11

    .line 124
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 127
    move-result v14

    .line 128
    if-eqz v14, :cond_6

    .line 130
    const/4 v14, -0x1

    .line 131
    const-string v15, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonVibrantColors (IconButtonDefaults.kt:745)"

    .line 133
    move-wide/from16 v16, v2

    .line 135
    const v2, -0x876fec7

    .line 138
    invoke-static {v2, v1, v14, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 141
    goto :goto_6

    .line 142
    :cond_6
    move-wide/from16 v16, v2

    .line 144
    :goto_6
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 146
    const/4 v2, 0x6

    .line 147
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 150
    move-result-object v0

    .line 151
    move-object/from16 v1, p0

    .line 153
    invoke-virtual {v1, v0}, Landroidx/compose/material3/kh;->h(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 156
    move-result-object v0

    .line 157
    move-object/from16 p1, v0

    .line 159
    move-wide/from16 p8, v4

    .line 161
    move-wide/from16 p6, v6

    .line 163
    move-wide/from16 p4, v8

    .line 165
    move-wide/from16 p10, v10

    .line 167
    move-wide/from16 p12, v12

    .line 169
    move-wide/from16 p2, v16

    .line 171
    invoke-virtual/range {p1 .. p13}, Landroidx/compose/material3/oi;->c(JJJJJJ)Landroidx/compose/material3/oi;

    .line 174
    move-result-object v0

    .line 175
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_7

    .line 181
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 184
    :cond_7
    return-object v0
.end method

.method public final R(I)J
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/kh$a;->b:Landroidx/compose/material3/kh$a$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/material3/kh$a;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    sget-object p1, Lc0/n2;->a:Lc0/n2;

    .line 14
    invoke-virtual {p1}, Lc0/n2;->g()F

    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1}, Lc0/n2;->h()F

    .line 21
    move-result p1

    .line 22
    :goto_0
    add-float/2addr p1, v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/material3/kh$a;->b()I

    .line 30
    move-result v1

    .line 31
    if-ne p1, v1, :cond_1

    .line 33
    sget-object p1, Lc0/n2;->a:Lc0/n2;

    .line 35
    invoke-virtual {p1}, Lc0/n2;->d()F

    .line 38
    move-result v0

    .line 39
    invoke-virtual {p1}, Lc0/n2;->d()F

    .line 42
    move-result p1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Landroidx/compose/material3/kh$a;->c()I

    .line 50
    move-result v0

    .line 51
    if-ne p1, v0, :cond_2

    .line 53
    sget-object p1, Lc0/n2;->a:Lc0/n2;

    .line 55
    invoke-virtual {p1}, Lc0/n2;->m()F

    .line 58
    move-result v0

    .line 59
    invoke-virtual {p1}, Lc0/n2;->n()F

    .line 62
    move-result p1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const/4 p1, 0x0

    .line 65
    int-to-float p1, p1

    .line 66
    :goto_1
    sget-object v0, Lc0/n2;->a:Lc0/n2;

    .line 68
    invoke-virtual {v0}, Lc0/n2;->f()F

    .line 71
    move-result v1

    .line 72
    add-float/2addr v1, p1

    .line 73
    invoke-virtual {v0}, Lc0/n2;->a()F

    .line 76
    move-result p1

    .line 77
    invoke-static {v1, p1}, Landroidx/compose/ui/unit/j;->b(FF)J

    .line 80
    move-result-wide v0

    .line 81
    return-wide v0
.end method

.method public final a(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;
    .locals 16
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/material3/o6;->y()Landroidx/compose/material3/jh;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v1, Landroidx/compose/material3/jh;

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 17
    move-result-wide v2

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 24
    move-result-wide v6

    .line 25
    sget-object v0, Lc0/u2;->a:Lc0/u2;

    .line 27
    invoke-virtual {v0}, Lc0/u2;->c()F

    .line 30
    move-result v10

    .line 31
    const/16 v14, 0xe

    .line 33
    const/4 v15, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v12, 0x0

    .line 36
    const/4 v13, 0x0

    .line 37
    move-wide/from16 v8, p2

    .line 39
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 42
    move-result-wide v4

    .line 43
    const/4 v10, 0x0

    .line 44
    move-wide v8, v4

    .line 45
    move-wide/from16 v4, p2

    .line 47
    invoke-direct/range {v1 .. v10}, Landroidx/compose/material3/jh;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 50
    move-object/from16 v0, p1

    .line 52
    invoke-virtual {v0, v1}, Landroidx/compose/material3/o6;->q1(Landroidx/compose/material3/jh;)V

    .line 55
    return-object v1

    .line 56
    :cond_0
    return-object v0
.end method

.method public final b(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->z()Landroidx/compose/material3/jh;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/jh;

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 19
    move-result-wide v3

    .line 20
    sget-object v5, Lc0/u2;->a:Lc0/u2;

    .line 22
    invoke-virtual {v5}, Lc0/u2;->a()Lc0/u;

    .line 25
    move-result-object v6

    .line 26
    invoke-static {v0, v6}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 29
    move-result-wide v6

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    move-object v1, v5

    .line 34
    move-wide v5, v6

    .line 35
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 38
    move-result-wide v7

    .line 39
    invoke-virtual {v1}, Lc0/u2;->b()Lc0/u;

    .line 42
    move-result-object v9

    .line 43
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 46
    move-result-wide v10

    .line 47
    invoke-virtual {v1}, Lc0/u2;->c()F

    .line 50
    move-result v12

    .line 51
    const/16 v16, 0xe

    .line 53
    const/16 v17, 0x0

    .line 55
    const/4 v13, 0x0

    .line 56
    const/4 v14, 0x0

    .line 57
    const/4 v15, 0x0

    .line 58
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 61
    move-result-wide v9

    .line 62
    const/4 v11, 0x0

    .line 63
    invoke-direct/range {v2 .. v11}, Landroidx/compose/material3/jh;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 66
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->r1(Landroidx/compose/material3/jh;)V

    .line 69
    return-object v2

    .line 70
    :cond_0
    return-object v1
.end method

.method public final c(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;
    .locals 17
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->A()Landroidx/compose/material3/oi;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/oi;

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 19
    move-result-wide v3

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 26
    move-result-wide v7

    .line 27
    sget-object v5, Lc0/u2;->a:Lc0/u2;

    .line 29
    invoke-virtual {v5}, Lc0/u2;->c()F

    .line 32
    move-result v11

    .line 33
    const/16 v15, 0xe

    .line 35
    const/16 v16, 0x0

    .line 37
    const/4 v12, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v14, 0x0

    .line 40
    move-wide/from16 v9, p2

    .line 42
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 45
    move-result-wide v11

    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    move-wide v9, v11

    .line 50
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 53
    move-result-wide v11

    .line 54
    invoke-virtual {v5}, Lc0/u2;->g()Lc0/u;

    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 61
    move-result-wide v13

    .line 62
    const/4 v15, 0x0

    .line 63
    move-wide/from16 v5, p2

    .line 65
    invoke-direct/range {v2 .. v15}, Landroidx/compose/material3/oi;-><init>(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 68
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->s1(Landroidx/compose/material3/oi;)V

    .line 71
    return-object v2

    .line 72
    :cond_0
    return-object v1
.end method

.method public final d(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;
    .locals 19
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->B()Landroidx/compose/material3/oi;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/oi;

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 19
    move-result-wide v3

    .line 20
    sget-object v5, Lc0/u2;->a:Lc0/u2;

    .line 22
    invoke-virtual {v5}, Lc0/u2;->k()Lc0/u;

    .line 25
    move-result-object v6

    .line 26
    invoke-static {v0, v6}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 29
    move-result-wide v6

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    move-object v9, v5

    .line 34
    move-wide v5, v6

    .line 35
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 38
    move-result-wide v7

    .line 39
    invoke-virtual {v9}, Lc0/u2;->b()Lc0/u;

    .line 42
    move-result-object v10

    .line 43
    invoke-static {v0, v10}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 46
    move-result-wide v11

    .line 47
    invoke-virtual {v9}, Lc0/u2;->c()F

    .line 50
    move-result v13

    .line 51
    const/16 v17, 0xe

    .line 53
    const/16 v18, 0x0

    .line 55
    const/4 v14, 0x0

    .line 56
    const/4 v15, 0x0

    .line 57
    const/16 v16, 0x0

    .line 59
    invoke-static/range {v11 .. v18}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 62
    move-result-wide v10

    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    move-object v1, v9

    .line 67
    move-wide v9, v10

    .line 68
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 71
    move-result-wide v11

    .line 72
    invoke-virtual {v1}, Lc0/u2;->g()Lc0/u;

    .line 75
    move-result-object v1

    .line 76
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 79
    move-result-wide v13

    .line 80
    const/4 v15, 0x0

    .line 81
    invoke-direct/range {v2 .. v15}, Landroidx/compose/material3/oi;-><init>(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 84
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->t1(Landroidx/compose/material3/oi;)V

    .line 87
    return-object v2

    .line 88
    :cond_0
    return-object v1
.end method

.method public final e(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;
    .locals 16
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/material3/o6;->J()Landroidx/compose/material3/jh;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v1, Landroidx/compose/material3/jh;

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 17
    move-result-wide v2

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 24
    move-result-wide v6

    .line 25
    sget-object v0, Lc0/w1;->a:Lc0/w1;

    .line 27
    invoke-virtual {v0}, Lc0/w1;->c()F

    .line 30
    move-result v10

    .line 31
    const/16 v14, 0xe

    .line 33
    const/4 v15, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v12, 0x0

    .line 36
    const/4 v13, 0x0

    .line 37
    move-wide/from16 v8, p2

    .line 39
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 42
    move-result-wide v4

    .line 43
    const/4 v10, 0x0

    .line 44
    move-wide v8, v4

    .line 45
    move-wide/from16 v4, p2

    .line 47
    invoke-direct/range {v1 .. v10}, Landroidx/compose/material3/jh;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 50
    move-object/from16 v0, p1

    .line 52
    invoke-virtual {v0, v1}, Landroidx/compose/material3/o6;->B1(Landroidx/compose/material3/jh;)V

    .line 55
    return-object v1

    .line 56
    :cond_0
    return-object v0
.end method

.method public final f(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->K()Landroidx/compose/material3/jh;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/jh;

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 19
    move-result-wide v3

    .line 20
    sget-object v5, Lc0/w1;->a:Lc0/w1;

    .line 22
    invoke-virtual {v5}, Lc0/w1;->a()Lc0/u;

    .line 25
    move-result-object v6

    .line 26
    invoke-static {v0, v6}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 29
    move-result-wide v6

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    move-object v1, v5

    .line 34
    move-wide v5, v6

    .line 35
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 38
    move-result-wide v7

    .line 39
    invoke-virtual {v1}, Lc0/w1;->b()Lc0/u;

    .line 42
    move-result-object v9

    .line 43
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 46
    move-result-wide v10

    .line 47
    invoke-virtual {v1}, Lc0/w1;->c()F

    .line 50
    move-result v12

    .line 51
    const/16 v16, 0xe

    .line 53
    const/16 v17, 0x0

    .line 55
    const/4 v13, 0x0

    .line 56
    const/4 v14, 0x0

    .line 57
    const/4 v15, 0x0

    .line 58
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 61
    move-result-wide v9

    .line 62
    const/4 v11, 0x0

    .line 63
    invoke-direct/range {v2 .. v11}, Landroidx/compose/material3/jh;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 66
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->C1(Landroidx/compose/material3/jh;)V

    .line 69
    return-object v2

    .line 70
    :cond_0
    return-object v1
.end method

.method public final g(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/oi;
    .locals 17
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->A()Landroidx/compose/material3/oi;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/oi;

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 19
    move-result-wide v3

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 26
    move-result-wide v7

    .line 27
    sget-object v1, Lc0/w1;->a:Lc0/w1;

    .line 29
    invoke-virtual {v1}, Lc0/w1;->c()F

    .line 32
    move-result v11

    .line 33
    const/16 v15, 0xe

    .line 35
    const/16 v16, 0x0

    .line 37
    const/4 v12, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v14, 0x0

    .line 40
    move-wide/from16 v9, p2

    .line 42
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 45
    move-result-wide v5

    .line 46
    invoke-virtual {v1}, Lc0/w1;->j()Lc0/u;

    .line 49
    move-result-object v9

    .line 50
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 53
    move-result-wide v11

    .line 54
    invoke-virtual {v1}, Lc0/w1;->j()Lc0/u;

    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 61
    move-result-wide v9

    .line 62
    invoke-static {v0, v9, v10}, Landroidx/compose/material3/r6;->f(Landroidx/compose/material3/o6;J)J

    .line 65
    move-result-wide v13

    .line 66
    const/4 v15, 0x0

    .line 67
    move-wide v9, v5

    .line 68
    move-wide/from16 v5, p2

    .line 70
    invoke-direct/range {v2 .. v15}, Landroidx/compose/material3/oi;-><init>(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 73
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->D1(Landroidx/compose/material3/oi;)V

    .line 76
    return-object v2

    .line 77
    :cond_0
    return-object v1
.end method

.method public final h(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->M()Landroidx/compose/material3/oi;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/oi;

    .line 11
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 19
    move-result-wide v3

    .line 20
    sget-object v5, Lc0/w1;->a:Lc0/w1;

    .line 22
    invoke-virtual {v5}, Lc0/w1;->p()Lc0/u;

    .line 25
    move-result-object v6

    .line 26
    invoke-static {v0, v6}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 29
    move-result-wide v6

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    move-object v1, v5

    .line 34
    move-wide v5, v6

    .line 35
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 38
    move-result-wide v7

    .line 39
    invoke-virtual {v1}, Lc0/w1;->b()Lc0/u;

    .line 42
    move-result-object v9

    .line 43
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 46
    move-result-wide v10

    .line 47
    invoke-virtual {v1}, Lc0/w1;->c()F

    .line 50
    move-result v12

    .line 51
    const/16 v16, 0xe

    .line 53
    const/16 v17, 0x0

    .line 55
    const/4 v13, 0x0

    .line 56
    const/4 v14, 0x0

    .line 57
    const/4 v15, 0x0

    .line 58
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 61
    move-result-wide v9

    .line 62
    invoke-virtual {v1}, Lc0/w1;->j()Lc0/u;

    .line 65
    move-result-object v11

    .line 66
    invoke-static {v0, v11}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 69
    move-result-wide v11

    .line 70
    invoke-virtual {v1}, Lc0/w1;->i()Lc0/u;

    .line 73
    move-result-object v1

    .line 74
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 77
    move-result-wide v13

    .line 78
    const/4 v15, 0x0

    .line 79
    invoke-direct/range {v2 .. v15}, Landroidx/compose/material3/oi;-><init>(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 82
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->D1(Landroidx/compose/material3/oi;)V

    .line 85
    return-object v2

    .line 86
    :cond_0
    return-object v1
.end method

.method public final i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:300)"

    .line 10
    const v2, -0x391e9009

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->q(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final j(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;
    .locals 4
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    and-int/lit8 v0, p11, 0x2

    .line 16
    if-eqz v0, :cond_1

    .line 18
    and-int/lit8 p3, p10, 0xe

    .line 20
    invoke-static {p1, p2, p9, p3}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 23
    move-result-wide p3

    .line 24
    :cond_1
    and-int/lit8 v0, p11, 0x4

    .line 26
    if-eqz v0, :cond_2

    .line 28
    sget-object p5, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 30
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 36
    move-result-wide p5

    .line 37
    :cond_2
    and-int/lit8 p11, p11, 0x8

    .line 39
    if-eqz p11, :cond_3

    .line 41
    sget-object p7, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 43
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 49
    move-result-wide p7

    .line 50
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 53
    move-result p11

    .line 54
    if-eqz p11, :cond_4

    .line 56
    const/4 p11, -0x1

    .line 57
    const-string v0, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:317)"

    .line 59
    const v1, -0xea1be5b

    .line 62
    invoke-static {v1, p10, p11, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 65
    :cond_4
    sget-object p10, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 67
    const/4 p11, 0x6

    .line 68
    invoke-virtual {p10, p9, p11}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 71
    move-result-object p9

    .line 72
    invoke-virtual {p0, p9}, Landroidx/compose/material3/kh;->q(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 75
    move-result-object p9

    .line 76
    move-wide p10, p7

    .line 77
    move-wide v2, p3

    .line 78
    move-object p3, p9

    .line 79
    move-wide p8, p5

    .line 80
    move-wide p4, p1

    .line 81
    move-wide p6, v2

    .line 82
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/jh;->c(JJJJ)Landroidx/compose/material3/jh;

    .line 85
    move-result-object p1

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_5

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 95
    :cond_5
    return-object p1
.end method

.method public final k(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButtonDefaults.kt:346)"

    .line 10
    const v2, -0x56bbfd71

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->r(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final l(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;
    .locals 18
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    move/from16 v1, p14

    .line 5
    and-int/lit8 v2, p15, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 17
    move-result-wide v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v2, p1

    .line 21
    :goto_0
    and-int/lit8 v4, p15, 0x2

    .line 23
    if-eqz v4, :cond_1

    .line 25
    sget-object v4, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 27
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 33
    move-result-wide v4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-wide/from16 v4, p3

    .line 37
    :goto_1
    and-int/lit8 v6, p15, 0x4

    .line 39
    if-eqz v6, :cond_2

    .line 41
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 43
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 49
    move-result-wide v6

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-wide/from16 v6, p5

    .line 53
    :goto_2
    and-int/lit8 v8, p15, 0x8

    .line 55
    if-eqz v8, :cond_3

    .line 57
    sget-object v8, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 59
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 65
    move-result-wide v8

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    move-wide/from16 v8, p7

    .line 69
    :goto_3
    and-int/lit8 v10, p15, 0x10

    .line 71
    if-eqz v10, :cond_4

    .line 73
    sget-object v10, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 75
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 81
    move-result-wide v10

    .line 82
    goto :goto_4

    .line 83
    :cond_4
    move-wide/from16 v10, p9

    .line 85
    :goto_4
    and-int/lit8 v12, p15, 0x20

    .line 87
    if-eqz v12, :cond_5

    .line 89
    shr-int/lit8 v12, v1, 0xc

    .line 91
    and-int/lit8 v12, v12, 0xe

    .line 93
    invoke-static {v10, v11, v0, v12}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 96
    move-result-wide v12

    .line 97
    goto :goto_5

    .line 98
    :cond_5
    move-wide/from16 v12, p11

    .line 100
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 103
    move-result v14

    .line 104
    if-eqz v14, :cond_6

    .line 106
    const/4 v14, -0x1

    .line 107
    const-string v15, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButtonDefaults.kt:370)"

    .line 109
    move-wide/from16 v16, v2

    .line 111
    const v2, 0x57d0aa93

    .line 114
    invoke-static {v2, v1, v14, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 117
    goto :goto_6

    .line 118
    :cond_6
    move-wide/from16 v16, v2

    .line 120
    :goto_6
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 122
    const/4 v2, 0x6

    .line 123
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 126
    move-result-object v0

    .line 127
    move-object/from16 v1, p0

    .line 129
    invoke-virtual {v1, v0}, Landroidx/compose/material3/kh;->r(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 132
    move-result-object v0

    .line 133
    move-object/from16 p1, v0

    .line 135
    move-wide/from16 p4, v4

    .line 137
    move-wide/from16 p6, v6

    .line 139
    move-wide/from16 p8, v8

    .line 141
    move-wide/from16 p10, v10

    .line 143
    move-wide/from16 p12, v12

    .line 145
    move-wide/from16 p2, v16

    .line 147
    invoke-virtual/range {p1 .. p13}, Landroidx/compose/material3/oi;->c(JJJJJJ)Landroidx/compose/material3/oi;

    .line 150
    move-result-object v0

    .line 151
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 154
    move-result v2

    .line 155
    if-eqz v2, :cond_7

    .line 157
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 160
    :cond_7
    return-object v0
.end method

.method public final m(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButtonDefaults.kt:407)"

    .line 10
    const v2, 0x443f5af9

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->s(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final n(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;
    .locals 4
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    and-int/lit8 v0, p11, 0x2

    .line 16
    if-eqz v0, :cond_1

    .line 18
    and-int/lit8 p3, p10, 0xe

    .line 20
    invoke-static {p1, p2, p9, p3}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 23
    move-result-wide p3

    .line 24
    :cond_1
    and-int/lit8 v0, p11, 0x4

    .line 26
    if-eqz v0, :cond_2

    .line 28
    sget-object p5, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 30
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 36
    move-result-wide p5

    .line 37
    :cond_2
    and-int/lit8 p11, p11, 0x8

    .line 39
    if-eqz p11, :cond_3

    .line 41
    sget-object p7, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 43
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 49
    move-result-wide p7

    .line 50
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 53
    move-result p11

    .line 54
    if-eqz p11, :cond_4

    .line 56
    const/4 p11, -0x1

    .line 57
    const-string v0, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButtonDefaults.kt:425)"

    .line 59
    const v1, 0x218b1463

    .line 62
    invoke-static {v1, p10, p11, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 65
    :cond_4
    sget-object p10, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 67
    const/4 p11, 0x6

    .line 68
    invoke-virtual {p10, p9, p11}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 71
    move-result-object p9

    .line 72
    invoke-virtual {p0, p9}, Landroidx/compose/material3/kh;->s(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 75
    move-result-object p9

    .line 76
    move-wide p10, p7

    .line 77
    move-wide v2, p3

    .line 78
    move-object p3, p9

    .line 79
    move-wide p8, p5

    .line 80
    move-wide p4, p1

    .line 81
    move-wide p6, v2

    .line 82
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/jh;->c(JJJJ)Landroidx/compose/material3/jh;

    .line 85
    move-result-object p1

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_5

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 95
    :cond_5
    return-object p1
.end method

.method public final o(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/oi;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButtonDefaults.kt:454)"

    .line 10
    const v2, 0x271f7a91

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->t(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final p(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/oi;
    .locals 18
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    move/from16 v1, p14

    .line 5
    and-int/lit8 v2, p15, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    sget-object v2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 17
    move-result-wide v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-wide/from16 v2, p1

    .line 21
    :goto_0
    and-int/lit8 v4, p15, 0x2

    .line 23
    if-eqz v4, :cond_1

    .line 25
    and-int/lit8 v4, v1, 0xe

    .line 27
    invoke-static {v2, v3, v0, v4}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 30
    move-result-wide v4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-wide/from16 v4, p3

    .line 34
    :goto_1
    and-int/lit8 v6, p15, 0x4

    .line 36
    if-eqz v6, :cond_2

    .line 38
    sget-object v6, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 40
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 46
    move-result-wide v6

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move-wide/from16 v6, p5

    .line 50
    :goto_2
    and-int/lit8 v8, p15, 0x8

    .line 52
    if-eqz v8, :cond_3

    .line 54
    sget-object v8, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 56
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 62
    move-result-wide v8

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    move-wide/from16 v8, p7

    .line 66
    :goto_3
    and-int/lit8 v10, p15, 0x10

    .line 68
    if-eqz v10, :cond_4

    .line 70
    sget-object v10, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 72
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 78
    move-result-wide v10

    .line 79
    goto :goto_4

    .line 80
    :cond_4
    move-wide/from16 v10, p9

    .line 82
    :goto_4
    and-int/lit8 v12, p15, 0x20

    .line 84
    if-eqz v12, :cond_5

    .line 86
    shr-int/lit8 v12, v1, 0xc

    .line 88
    and-int/lit8 v12, v12, 0xe

    .line 90
    invoke-static {v10, v11, v0, v12}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 93
    move-result-wide v12

    .line 94
    goto :goto_5

    .line 95
    :cond_5
    move-wide/from16 v12, p11

    .line 97
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 100
    move-result v14

    .line 101
    if-eqz v14, :cond_6

    .line 103
    const/4 v14, -0x1

    .line 104
    const-string v15, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButtonDefaults.kt:476)"

    .line 106
    move-wide/from16 v16, v2

    .line 108
    const v2, 0x7f00a351

    .line 111
    invoke-static {v2, v1, v14, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 114
    goto :goto_6

    .line 115
    :cond_6
    move-wide/from16 v16, v2

    .line 117
    :goto_6
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 119
    const/4 v2, 0x6

    .line 120
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 123
    move-result-object v0

    .line 124
    move-object/from16 v1, p0

    .line 126
    invoke-virtual {v1, v0}, Landroidx/compose/material3/kh;->t(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;

    .line 129
    move-result-object v0

    .line 130
    move-object/from16 p1, v0

    .line 132
    move-wide/from16 p4, v4

    .line 134
    move-wide/from16 p6, v6

    .line 136
    move-wide/from16 p8, v8

    .line 138
    move-wide/from16 p10, v10

    .line 140
    move-wide/from16 p12, v12

    .line 142
    move-wide/from16 p2, v16

    .line 144
    invoke-virtual/range {p1 .. p13}, Landroidx/compose/material3/oi;->c(JJJJJJ)Landroidx/compose/material3/oi;

    .line 147
    move-result-object v0

    .line 148
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_7

    .line 154
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 157
    :cond_7
    return-object v0
.end method

.method public final q(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->s()Landroidx/compose/material3/jh;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/jh;

    .line 11
    sget-object v1, Lc0/u0;->a:Lc0/u0;

    .line 13
    invoke-virtual {v1}, Lc0/u0;->b()Lc0/u;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {v1}, Lc0/u0;->a()Lc0/u;

    .line 24
    move-result-object v5

    .line 25
    invoke-static {v0, v5}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 28
    move-result-wide v5

    .line 29
    invoke-virtual {v1}, Lc0/u0;->d()Lc0/u;

    .line 32
    move-result-object v7

    .line 33
    invoke-static {v0, v7}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 36
    move-result-wide v8

    .line 37
    invoke-virtual {v1}, Lc0/u0;->e()F

    .line 40
    move-result v10

    .line 41
    const/16 v14, 0xe

    .line 43
    const/4 v15, 0x0

    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x0

    .line 46
    const/4 v13, 0x0

    .line 47
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 50
    move-result-wide v7

    .line 51
    invoke-virtual {v1}, Lc0/u0;->c()Lc0/u;

    .line 54
    move-result-object v9

    .line 55
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 58
    move-result-wide v10

    .line 59
    invoke-virtual {v1}, Lc0/u0;->f()F

    .line 62
    move-result v12

    .line 63
    const/16 v16, 0xe

    .line 65
    const/16 v17, 0x0

    .line 67
    const/4 v14, 0x0

    .line 68
    const/4 v15, 0x0

    .line 69
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v9

    .line 73
    const/4 v11, 0x0

    .line 74
    invoke-direct/range {v2 .. v11}, Landroidx/compose/material3/jh;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->k1(Landroidx/compose/material3/jh;)V

    .line 80
    return-object v2

    .line 81
    :cond_0
    return-object v1
.end method

.method public final r(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->t()Landroidx/compose/material3/oi;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/oi;

    .line 11
    sget-object v1, Lc0/u0;->a:Lc0/u0;

    .line 13
    invoke-virtual {v1}, Lc0/u0;->p()Lc0/u;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {v1}, Lc0/u0;->o()Lc0/u;

    .line 24
    move-result-object v5

    .line 25
    invoke-static {v0, v5}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 28
    move-result-wide v5

    .line 29
    invoke-virtual {v1}, Lc0/u0;->d()Lc0/u;

    .line 32
    move-result-object v7

    .line 33
    invoke-static {v0, v7}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 36
    move-result-wide v8

    .line 37
    invoke-virtual {v1}, Lc0/u0;->e()F

    .line 40
    move-result v10

    .line 41
    const/16 v14, 0xe

    .line 43
    const/4 v15, 0x0

    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x0

    .line 46
    const/4 v13, 0x0

    .line 47
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 50
    move-result-wide v7

    .line 51
    invoke-virtual {v1}, Lc0/u0;->c()Lc0/u;

    .line 54
    move-result-object v9

    .line 55
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 58
    move-result-wide v10

    .line 59
    invoke-virtual {v1}, Lc0/u0;->f()F

    .line 62
    move-result v12

    .line 63
    const/16 v16, 0xe

    .line 65
    const/16 v17, 0x0

    .line 67
    const/4 v14, 0x0

    .line 68
    const/4 v15, 0x0

    .line 69
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v9

    .line 73
    invoke-virtual {v1}, Lc0/u0;->k()Lc0/u;

    .line 76
    move-result-object v11

    .line 77
    invoke-static {v0, v11}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 80
    move-result-wide v11

    .line 81
    invoke-virtual {v1}, Lc0/u0;->j()Lc0/u;

    .line 84
    move-result-object v1

    .line 85
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 88
    move-result-wide v13

    .line 89
    const/4 v15, 0x0

    .line 90
    invoke-direct/range {v2 .. v15}, Landroidx/compose/material3/oi;-><init>(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 93
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->l1(Landroidx/compose/material3/oi;)V

    .line 96
    return-object v2

    .line 97
    :cond_0
    return-object v1
.end method

.method public final s(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->v()Landroidx/compose/material3/jh;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/jh;

    .line 11
    sget-object v1, Lc0/x0;->a:Lc0/x0;

    .line 13
    invoke-virtual {v1}, Lc0/x0;->b()Lc0/u;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {v1}, Lc0/x0;->a()Lc0/u;

    .line 24
    move-result-object v5

    .line 25
    invoke-static {v0, v5}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 28
    move-result-wide v5

    .line 29
    invoke-virtual {v1}, Lc0/x0;->d()Lc0/u;

    .line 32
    move-result-object v7

    .line 33
    invoke-static {v0, v7}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 36
    move-result-wide v8

    .line 37
    invoke-virtual {v1}, Lc0/x0;->e()F

    .line 40
    move-result v10

    .line 41
    const/16 v14, 0xe

    .line 43
    const/4 v15, 0x0

    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x0

    .line 46
    const/4 v13, 0x0

    .line 47
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 50
    move-result-wide v7

    .line 51
    invoke-virtual {v1}, Lc0/x0;->c()Lc0/u;

    .line 54
    move-result-object v9

    .line 55
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 58
    move-result-wide v10

    .line 59
    invoke-virtual {v1}, Lc0/x0;->f()F

    .line 62
    move-result v12

    .line 63
    const/16 v16, 0xe

    .line 65
    const/16 v17, 0x0

    .line 67
    const/4 v14, 0x0

    .line 68
    const/4 v15, 0x0

    .line 69
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v9

    .line 73
    const/4 v11, 0x0

    .line 74
    invoke-direct/range {v2 .. v11}, Landroidx/compose/material3/jh;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->n1(Landroidx/compose/material3/jh;)V

    .line 80
    return-object v2

    .line 81
    :cond_0
    return-object v1
.end method

.method public final t(Landroidx/compose/material3/o6;)Landroidx/compose/material3/oi;
    .locals 18
    .param p1    # Landroidx/compose/material3/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/o6;->w()Landroidx/compose/material3/oi;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    new-instance v2, Landroidx/compose/material3/oi;

    .line 11
    sget-object v1, Lc0/x0;->a:Lc0/x0;

    .line 13
    invoke-virtual {v1}, Lc0/x0;->p()Lc0/u;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v0, v3}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual {v1}, Lc0/x0;->o()Lc0/u;

    .line 24
    move-result-object v5

    .line 25
    invoke-static {v0, v5}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 28
    move-result-wide v5

    .line 29
    invoke-virtual {v1}, Lc0/x0;->d()Lc0/u;

    .line 32
    move-result-object v7

    .line 33
    invoke-static {v0, v7}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 36
    move-result-wide v8

    .line 37
    invoke-virtual {v1}, Lc0/x0;->e()F

    .line 40
    move-result v10

    .line 41
    const/16 v14, 0xe

    .line 43
    const/4 v15, 0x0

    .line 44
    const/4 v11, 0x0

    .line 45
    const/4 v12, 0x0

    .line 46
    const/4 v13, 0x0

    .line 47
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 50
    move-result-wide v7

    .line 51
    invoke-virtual {v1}, Lc0/x0;->c()Lc0/u;

    .line 54
    move-result-object v9

    .line 55
    invoke-static {v0, v9}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 58
    move-result-wide v10

    .line 59
    invoke-virtual {v1}, Lc0/x0;->f()F

    .line 62
    move-result v12

    .line 63
    const/16 v16, 0xe

    .line 65
    const/16 v17, 0x0

    .line 67
    const/4 v14, 0x0

    .line 68
    const/4 v15, 0x0

    .line 69
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v9

    .line 73
    invoke-virtual {v1}, Lc0/x0;->k()Lc0/u;

    .line 76
    move-result-object v11

    .line 77
    invoke-static {v0, v11}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 80
    move-result-wide v11

    .line 81
    invoke-virtual {v1}, Lc0/x0;->j()Lc0/u;

    .line 84
    move-result-object v1

    .line 85
    invoke-static {v0, v1}, Landroidx/compose/material3/r6;->o(Landroidx/compose/material3/o6;Lc0/u;)J

    .line 88
    move-result-wide v13

    .line 89
    const/4 v15, 0x0

    .line 90
    invoke-direct/range {v2 .. v15}, Landroidx/compose/material3/oi;-><init>(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 93
    invoke-virtual {v0, v2}, Landroidx/compose/material3/o6;->o1(Landroidx/compose/material3/oi;)V

    .line 96
    return-object v2

    .line 97
    :cond_0
    return-object v1
.end method

.method public final u(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getFilledShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButtonDefaults.kt:853)"

    .line 10
    const v2, 0x5bf53325

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/n2;->a:Lc0/n2;

    .line 18
    invoke-virtual {p2}, Lc0/n2;->b()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final v(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getOutlinedShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.<get-outlinedShape> (IconButtonDefaults.kt:857)"

    .line 10
    const v2, -0x65b4ef9b

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/n2;->a:Lc0/n2;

    .line 18
    invoke-virtual {p2}, Lc0/n2;->b()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final w(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getStandardShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.<get-standardShape> (IconButtonDefaults.kt:849)"

    .line 10
    const v2, -0x167a3625

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/n2;->a:Lc0/n2;

    .line 18
    invoke-virtual {p2}, Lc0/n2;->b()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method

.method public final x(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;
    .locals 11
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:42)"

    .line 10
    const v2, -0x3dd36e47

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Landroidx/compose/ui/graphics/h2;

    .line 26
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 29
    move-result-wide v0

    .line 30
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 32
    const/4 v2, 0x6

    .line 33
    invoke-virtual {p2, p1, v2}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1, v0, v1}, Landroidx/compose/material3/kh;->a(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroidx/compose/material3/jh;->f()J

    .line 44
    move-result-wide v2

    .line 45
    invoke-static {v2, v3, v0, v1}, Lkotlin/ULong;->o(JJ)Z

    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    sget-object p2, Lc0/u2;->a:Lc0/u2;

    .line 54
    invoke-virtual {p2}, Lc0/u2;->c()F

    .line 57
    move-result v2

    .line 58
    const/16 v6, 0xe

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 67
    move-result-wide v7

    .line 68
    const/4 v9, 0x5

    .line 69
    const/4 v10, 0x0

    .line 70
    move-wide v3, v0

    .line 71
    const-wide/16 v1, 0x0

    .line 73
    const-wide/16 v5, 0x0

    .line 75
    move-object v0, p1

    .line 76
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/jh;->d(Landroidx/compose/material3/jh;JJJJILjava/lang/Object;)Landroidx/compose/material3/jh;

    .line 79
    move-result-object p1

    .line 80
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result p2

    .line 84
    if-eqz p2, :cond_2

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 89
    :cond_2
    return-object p1
.end method

.method public final y(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/jh;
    .locals 11
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p9

    .line 3
    and-int/lit8 v1, p11, 0x1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 15
    move-result-wide p1

    .line 16
    :cond_0
    and-int/lit8 v1, p11, 0x2

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroidx/compose/ui/graphics/h2;

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 33
    move-result-wide v1

    .line 34
    move-wide v3, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-wide v3, p3

    .line 37
    :goto_0
    and-int/lit8 v1, p11, 0x4

    .line 39
    if-eqz v1, :cond_2

    .line 41
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 49
    move-result-wide v1

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-wide/from16 v1, p5

    .line 53
    :goto_1
    and-int/lit8 v5, p11, 0x8

    .line 55
    if-eqz v5, :cond_3

    .line 57
    sget-object v5, Lc0/u2;->a:Lc0/u2;

    .line 59
    invoke-virtual {v5}, Lc0/u2;->c()F

    .line 62
    move-result v5

    .line 63
    const/16 v9, 0xe

    .line 65
    const/4 v10, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v8, 0x0

    .line 69
    invoke-static/range {v3 .. v10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 72
    move-result-wide v5

    .line 73
    goto :goto_2

    .line 74
    :cond_3
    move-wide/from16 v5, p7

    .line 76
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_4

    .line 82
    const/4 v7, -0x1

    .line 83
    const-string v8, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButtonDefaults.kt:78)"

    .line 85
    const v9, -0x61b3ba5d

    .line 88
    move/from16 v10, p10

    .line 90
    invoke-static {v9, v10, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 93
    :cond_4
    sget-object v7, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 95
    const/4 v8, 0x6

    .line 96
    invoke-virtual {v7, v0, v8}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 99
    move-result-object v7

    .line 100
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 103
    move-result-object v8

    .line 104
    invoke-interface {v0, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 110
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 113
    move-result-wide v8

    .line 114
    invoke-virtual {p0, v7, v8, v9}, Landroidx/compose/material3/kh;->a(Landroidx/compose/material3/o6;J)Landroidx/compose/material3/jh;

    .line 117
    move-result-object v0

    .line 118
    move-wide p4, p1

    .line 119
    move-object p3, v0

    .line 120
    move-wide/from16 p8, v1

    .line 122
    move-wide/from16 p6, v3

    .line 124
    move-wide/from16 p10, v5

    .line 126
    invoke-virtual/range {p3 .. p11}, Landroidx/compose/material3/jh;->c(JJJJ)Landroidx/compose/material3/jh;

    .line 129
    move-result-object p1

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 133
    move-result p2

    .line 134
    if-eqz p2, :cond_5

    .line 136
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 139
    :cond_5
    return-object p1
.end method

.method public final z(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/jh;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.IconButtonDefaults.iconButtonVibrantColors (IconButtonDefaults.kt:110)"

    .line 10
    const v2, 0x6a4a827

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Landroidx/compose/material3/kh;->b(Landroidx/compose/material3/o6;)Landroidx/compose/material3/jh;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method
