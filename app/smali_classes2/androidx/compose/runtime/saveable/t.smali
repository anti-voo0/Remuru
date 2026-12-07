.class final Landroidx/compose/runtime/saveable/t;
.super Ljava/lang/Object;
.source "SaveableStateHolder.kt"

# interfaces
.implements Landroidx/compose/runtime/saveable/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/saveable/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,129:1\n142#2,3:130\n145#2,2:145\n1047#3,6:133\n1047#3,6:139\n357#4,4:147\n329#4,6:151\n339#4,3:158\n342#4,9:162\n361#4:171\n1399#5:157\n1270#5:161\n1#6:172\n68#7,5:173\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n72#1:130,3\n72#1:145,2\n73#1:133,6\n87#1:139,6\n102#1:147,4\n102#1:151,6\n102#1:158,3\n102#1:162,9\n102#1:171\n102#1:157\n102#1:161\n91#1:173,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0019B1\u0012(\u0008\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ1\u0010\n\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u0004\u0018\u00010\u0002H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJC\u0010\u0010\u001a\u00020\u000f*\u00020\u000c2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J*\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00032\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0012\u00a2\u0006\u0002\u0008\u0013H\u0017\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000c0\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\'0&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010(\u00a8\u0006*"
    }
    d2 = {
        "Landroidx/compose/runtime/saveable/t;",
        "Landroidx/compose/runtime/saveable/n;",
        "",
        "",
        "",
        "",
        "",
        "savedStates",
        "<init>",
        "(Ljava/util/Map;)V",
        "r",
        "()Ljava/util/Map;",
        "Landroidx/compose/runtime/saveable/w;",
        "map",
        "key",
        "",
        "s",
        "(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "content",
        "e",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "d",
        "(Ljava/lang/Object;)V",
        "a",
        "Ljava/util/Map;",
        "Landroidx/collection/r2;",
        "b",
        "Landroidx/collection/r2;",
        "registries",
        "c",
        "Landroidx/compose/runtime/saveable/w;",
        "q",
        "()Landroidx/compose/runtime/saveable/w;",
        "t",
        "(Landroidx/compose/runtime/saveable/w;)V",
        "parentSaveableStateRegistry",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/jvm/functions/Function1;",
        "canBeSaved",
        "runtime-saveable"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,129:1\n142#2,3:130\n145#2,2:145\n1047#3,6:133\n1047#3,6:139\n357#4,4:147\n329#4,6:151\n339#4,3:158\n342#4,9:162\n361#4:171\n1399#5:157\n1270#5:161\n1#6:172\n68#7,5:173\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n72#1:130,3\n72#1:145,2\n73#1:133,6\n87#1:139,6\n102#1:147,4\n102#1:151,6\n102#1:158,3\n102#1:162,9\n102#1:171\n102#1:157\n102#1:161\n91#1:173,5\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/compose/runtime/saveable/t$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/runtime/saveable/t;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Landroidx/compose/runtime/saveable/w;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/runtime/saveable/w;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/saveable/t$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/saveable/t;->e:Landroidx/compose/runtime/saveable/t$a;

    .line 8
    new-instance v0, Landroidx/compose/runtime/saveable/r;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/runtime/saveable/s;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    new-instance v2, Landroidx/compose/runtime/saveable/g0$a;

    .line 20
    invoke-direct {v2, v0, v1}, Landroidx/compose/runtime/saveable/g0$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V

    .line 23
    sput-object v2, Landroidx/compose/runtime/saveable/t;->f:Landroidx/compose/runtime/saveable/d0;

    .line 25
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/runtime/saveable/t;-><init>(Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 0
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/runtime/saveable/t;->a:Ljava/util/Map;

    .line 4
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/runtime/saveable/t;->b:Landroidx/collection/r2;

    .line 5
    new-instance p1, Landroidx/compose/runtime/saveable/o;

    invoke-direct {p1, p0}, Landroidx/compose/runtime/saveable/o;-><init>(Landroidx/compose/runtime/saveable/t;)V

    iput-object p1, p0, Landroidx/compose/runtime/saveable/t;->d:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 6
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/runtime/saveable/t;-><init>(Ljava/util/Map;)V

    return-void
.end method

.method public static a(Ljava/util/Map;)Landroidx/compose/runtime/saveable/t;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/saveable/t;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/saveable/t;-><init>(Ljava/util/Map;)V

    .line 6
    return-object v0
.end method

.method public static synthetic b(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/runtime/saveable/t;->i(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/saveable/t;->p(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static f(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/runtime/saveable/t;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p1}, Landroidx/compose/runtime/saveable/t;->r()Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Landroidx/compose/runtime/saveable/b0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/saveable/t;->h(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Landroidx/compose/runtime/saveable/b0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Landroidx/compose/runtime/saveable/b0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/compose/runtime/saveable/t;->b:Landroidx/collection/r2;

    .line 3
    invoke-virtual {p3, p1}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 6
    move-result p3

    .line 7
    if-nez p3, :cond_0

    .line 9
    iget-object p3, p0, Landroidx/compose/runtime/saveable/t;->a:Ljava/util/Map;

    .line 11
    invoke-interface {p3, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object p3, p0, Landroidx/compose/runtime/saveable/t;->b:Landroidx/collection/r2;

    .line 16
    invoke-virtual {p3, p1, p2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    new-instance p3, Landroidx/compose/runtime/saveable/t$b;

    .line 21
    invoke-direct {p3, p0, p1, p2}, Landroidx/compose/runtime/saveable/t$b;-><init>(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Landroidx/compose/runtime/saveable/b0;)V

    .line 24
    return-object p3

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 27
    const-string p2, "Key "

    .line 29
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    const-string p1, " was used multiple times "

    .line 37
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    move-result-object p0

    .line 44
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    move-result-object p0

    .line 50
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1
.end method

.method private static final i(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-virtual {p0, p1, p2, p4, p3}, Landroidx/compose/runtime/saveable/t;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final j(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/runtime/saveable/t;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p1}, Landroidx/compose/runtime/saveable/t;->r()Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final k(Ljava/util/Map;)Landroidx/compose/runtime/saveable/t;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/saveable/t;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/saveable/t;-><init>(Ljava/util/Map;)V

    .line 6
    return-object v0
.end method

.method public static final synthetic l(Landroidx/compose/runtime/saveable/t;)Landroidx/collection/r2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/saveable/t;->b:Landroidx/collection/r2;

    .line 3
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/runtime/saveable/t;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/saveable/t;->a:Ljava/util/Map;

    .line 3
    return-object p0
.end method

.method public static final synthetic n()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/saveable/t;->f:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method

.method public static final synthetic o(Landroidx/compose/runtime/saveable/t;Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/runtime/saveable/t;->s(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method private static final p(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/saveable/t;->c:Landroidx/compose/runtime/saveable/w;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0, p1}, Landroidx/compose/runtime/saveable/w;->a(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method private final r()Ljava/util/Map;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/runtime/saveable/t;->a:Ljava/util/Map;

    .line 5
    iget-object v2, v0, Landroidx/compose/runtime/saveable/t;->b:Landroidx/collection/r2;

    .line 7
    iget-object v3, v2, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 9
    iget-object v4, v2, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 11
    iget-object v2, v2, Landroidx/collection/h3;->a:[J

    .line 13
    array-length v5, v2

    .line 14
    add-int/lit8 v5, v5, -0x2

    .line 16
    if-ltz v5, :cond_3

    .line 18
    const/4 v6, 0x0

    .line 19
    move v7, v6

    .line 20
    :goto_0
    aget-wide v8, v2, v7

    .line 22
    not-long v10, v8

    .line 23
    const/4 v12, 0x7

    .line 24
    shl-long/2addr v10, v12

    .line 25
    and-long/2addr v10, v8

    .line 26
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 31
    and-long/2addr v10, v12

    .line 32
    cmp-long v10, v10, v12

    .line 34
    if-eqz v10, :cond_2

    .line 36
    sub-int v10, v7, v5

    .line 38
    not-int v10, v10

    .line 39
    ushr-int/lit8 v10, v10, 0x1f

    .line 41
    const/16 v11, 0x8

    .line 43
    rsub-int/lit8 v10, v10, 0x8

    .line 45
    move v12, v6

    .line 46
    :goto_1
    if-ge v12, v10, :cond_1

    .line 48
    const-wide/16 v13, 0xff

    .line 50
    and-long/2addr v13, v8

    .line 51
    const-wide/16 v15, 0x80

    .line 53
    cmp-long v13, v13, v15

    .line 55
    if-gez v13, :cond_0

    .line 57
    shl-int/lit8 v13, v7, 0x3

    .line 59
    add-int/2addr v13, v12

    .line 60
    aget-object v14, v3, v13

    .line 62
    aget-object v13, v4, v13

    .line 64
    check-cast v13, Landroidx/compose/runtime/saveable/w;

    .line 66
    invoke-direct {v0, v13, v1, v14}, Landroidx/compose/runtime/saveable/t;->s(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V

    .line 69
    :cond_0
    shr-long/2addr v8, v11

    .line 70
    add-int/lit8 v12, v12, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    if-ne v10, v11, :cond_3

    .line 75
    :cond_2
    if-eq v7, v5, :cond_3

    .line 77
    add-int/lit8 v7, v7, 0x1

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_4

    .line 86
    const/4 v1, 0x0

    .line 87
    :cond_4
    return-object v1
.end method

.method private final s(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/saveable/w;",
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/runtime/saveable/w;->c()Ljava/util/Map;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {p2, p3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/t;->b:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/saveable/t;->a:Ljava/util/Map;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    :cond_0
    return-void
.end method

.method public e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x10f1
        key = 0x1fcd8740
        startOffset = 0xc61
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x1fcd8740

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 58
    const/16 v3, 0x92

    .line 60
    if-eq v2, v3, :cond_6

    .line 62
    const/4 v2, 0x1

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    const/4 v2, 0x0

    .line 65
    :goto_4
    and-int/lit8 v3, v1, 0x1

    .line 67
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_c

    .line 73
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_7

    .line 79
    const/4 v2, -0x1

    .line 80
    const-string v3, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:70)"

    .line 82
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 85
    :cond_7
    const/16 v0, 0xcf

    .line 87
    invoke-interface {p3, v0, p1}, Landroidx/compose/runtime/h0;->B(ILjava/lang/Object;)V

    .line 90
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 93
    move-result-object v0

    .line 94
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 96
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 99
    move-result-object v3

    .line 100
    if-ne v0, v3, :cond_9

    .line 102
    iget-object v0, p0, Landroidx/compose/runtime/saveable/t;->d:Lkotlin/jvm/functions/Function1;

    .line 104
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/lang/Boolean;

    .line 110
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_8

    .line 116
    new-instance v0, Landroidx/compose/runtime/saveable/b0;

    .line 118
    iget-object v3, p0, Landroidx/compose/runtime/saveable/t;->a:Ljava/util/Map;

    .line 120
    invoke-interface {v3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    move-result-object v3

    .line 124
    check-cast v3, Ljava/util/Map;

    .line 126
    iget-object v4, p0, Landroidx/compose/runtime/saveable/t;->d:Lkotlin/jvm/functions/Function1;

    .line 128
    invoke-static {v3, v4}, Landroidx/compose/runtime/saveable/z;->c(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/w;

    .line 131
    move-result-object v3

    .line 132
    invoke-direct {v0, v3}, Landroidx/compose/runtime/saveable/b0;-><init>(Landroidx/compose/runtime/saveable/w;)V

    .line 135
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 138
    goto :goto_5

    .line 139
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 141
    const-string p3, "Type of the key "

    .line 143
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    const-string p1, " is not supported. On Android you can only use types which can be stored inside the Bundle."

    .line 151
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    move-result-object p1

    .line 158
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 160
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 163
    move-result-object p1

    .line 164
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 167
    throw p2

    .line 168
    :cond_9
    :goto_5
    check-cast v0, Landroidx/compose/runtime/saveable/b0;

    .line 170
    invoke-static {}, Landroidx/compose/runtime/saveable/z;->g()Landroidx/compose/runtime/g6;

    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v3, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 177
    move-result-object v3

    .line 178
    invoke-static {}, Lq3/b;->c()Landroidx/compose/runtime/g6;

    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v4, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 185
    move-result-object v4

    .line 186
    filled-new-array {v3, v4}, [Landroidx/compose/runtime/h6;

    .line 189
    move-result-object v3

    .line 190
    sget v4, Landroidx/compose/runtime/h6;->i:I

    .line 192
    and-int/lit8 v1, v1, 0x70

    .line 194
    or-int/2addr v1, v4

    .line 195
    invoke-static {v3, p2, p3, v1}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 198
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 203
    move-result v3

    .line 204
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 207
    move-result v4

    .line 208
    or-int/2addr v3, v4

    .line 209
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 212
    move-result v4

    .line 213
    or-int/2addr v3, v4

    .line 214
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 217
    move-result-object v4

    .line 218
    if-nez v3, :cond_a

    .line 220
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 223
    move-result-object v2

    .line 224
    if-ne v4, v2, :cond_b

    .line 226
    :cond_a
    new-instance v4, Landroidx/compose/runtime/saveable/p;

    .line 228
    invoke-direct {v4, p0, p1, v0}, Landroidx/compose/runtime/saveable/p;-><init>(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Landroidx/compose/runtime/saveable/b0;)V

    .line 231
    invoke-interface {p3, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 234
    :cond_b
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 236
    const/4 v0, 0x6

    .line 237
    invoke-static {v1, v4, p3, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 240
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->p0()V

    .line 243
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 246
    move-result v0

    .line 247
    if-eqz v0, :cond_d

    .line 249
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 252
    goto :goto_6

    .line 253
    :cond_c
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 256
    :cond_d
    :goto_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 259
    move-result-object p3

    .line 260
    if-eqz p3, :cond_e

    .line 262
    new-instance v0, Landroidx/compose/runtime/saveable/q;

    .line 264
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/compose/runtime/saveable/q;-><init>(Landroidx/compose/runtime/saveable/t;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;I)V

    .line 267
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 269
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 272
    :cond_e
    return-void
.end method

.method public final q()Landroidx/compose/runtime/saveable/w;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/t;->c:Landroidx/compose/runtime/saveable/w;

    .line 3
    return-object v0
.end method

.method public final t(Landroidx/compose/runtime/saveable/w;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/saveable/w;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/saveable/t;->c:Landroidx/compose/runtime/saveable/w;

    .line 3
    return-void
.end method
