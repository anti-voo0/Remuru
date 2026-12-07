.class public final Landroidx/compose/ui/semantics/s;
.super Ljava/lang/Object;
.source "SemanticsConfiguration.kt"

# interfaces
.implements Landroidx/compose/ui/semantics/k0;
.implements Ljava/lang/Iterable;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/ui/semantics/k0;",
        "Ljava/lang/Iterable<",
        "Ljava/util/Map$Entry<",
        "+",
        "Landroidx/compose/ui/semantics/j0<",
        "*>;+",
        "Ljava/lang/Object;",
        ">;>;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSemanticsConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,210:1\n320#2:211\n320#2:212\n320#2:213\n385#2:215\n357#2,4:216\n329#2,6:220\n339#2,3:227\n342#2,9:231\n361#2:240\n386#2:241\n357#2,4:242\n329#2,6:246\n339#2,3:253\n342#2,9:257\n361#2:266\n357#2,4:267\n329#2,6:271\n339#2,3:278\n342#2,9:282\n361#2:291\n357#2,4:292\n329#2,6:296\n339#2,3:303\n342#2,9:307\n361#2:316\n1#3:214\n1399#4:226\n1270#4:230\n1399#4:252\n1270#4:256\n1399#4:277\n1270#4:281\n1399#4:302\n1270#4:306\n*S KotlinDebug\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n*L\n48#1:211\n56#1:212\n62#1:213\n90#1:215\n90#1:216,4\n90#1:220,6\n90#1:227,3\n90#1:231,9\n90#1:240\n90#1:241\n112#1:242,4\n112#1:246,6\n112#1:253,3\n112#1:257,9\n112#1:266\n139#1:267,4\n139#1:271,6\n139#1:278,3\n139#1:282,9\n139#1:291\n196#1:292,4\n196#1:296,6\n196#1:303,3\n196#1:307,9\n196#1:316\n90#1:226\n90#1:230\n112#1:252\n112#1:256\n139#1:277\n139#1:281\n196#1:302\n196#1:306\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010(\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u001a\u0012\u0016\u0012\u0014\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002B\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J$\u0010\n\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ/\u0010\u000e\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00042\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ3\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ(\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0011H\u0096\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J,\u0010\u0016\u001a\u00020\u0015\"\u0004\u0008\u0000\u0010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J$\u0010\u0019\u001a\u00020\u0018\"\u0004\u0008\u0000\u0010\u00082\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\"\u0010#J\u001a\u0010%\u001a\u00020\u00182\u0008\u0010$\u001a\u0004\u0018\u00010\u0005H\u0096\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008+\u0010,R,\u00102\u001a\u0014\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050-8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R*\u00105\u001a\u0016\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u00104R\"\u00108\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u00107R\"\u0010>\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010\u001c\"\u0004\u0008<\u0010=R\"\u0010A\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010:\u001a\u0004\u0008?\u0010\u001c\"\u0004\u0008@\u0010=R \u0010E\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0004\u0018\u00010B8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010D\u00a8\u0006F"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/s;",
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "",
        "Landroidx/compose/ui/semantics/j0;",
        "",
        "<init>",
        "()V",
        "T",
        "key",
        "l",
        "(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;",
        "Lkotlin/Function0;",
        "defaultValue",
        "n",
        "(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "o",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "value",
        "",
        "b",
        "(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V",
        "",
        "e",
        "(Landroidx/compose/ui/semantics/j0;)Z",
        "i",
        "()Z",
        "child",
        "w",
        "(Landroidx/compose/ui/semantics/s;)V",
        "peer",
        "c",
        "j",
        "()Landroidx/compose/ui/semantics/s;",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "Landroidx/collection/r2;",
        "a",
        "Landroidx/collection/r2;",
        "q",
        "()Landroidx/collection/r2;",
        "props",
        "",
        "Ljava/util/Map;",
        "mapWrapper",
        "Landroidx/collection/s2;",
        "Landroidx/collection/s2;",
        "_accessibilityExtraKeys",
        "d",
        "Z",
        "t",
        "z",
        "(Z)V",
        "isMergingSemanticsOfDescendants",
        "s",
        "x",
        "isClearingSemantics",
        "Landroidx/collection/j3;",
        "m",
        "()Landroidx/collection/j3;",
        "accessibilityExtraKeys",
        "ui"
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
        "SMAP\nSemanticsConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,210:1\n320#2:211\n320#2:212\n320#2:213\n385#2:215\n357#2,4:216\n329#2,6:220\n339#2,3:227\n342#2,9:231\n361#2:240\n386#2:241\n357#2,4:242\n329#2,6:246\n339#2,3:253\n342#2,9:257\n361#2:266\n357#2,4:267\n329#2,6:271\n339#2,3:278\n342#2,9:282\n361#2:291\n357#2,4:292\n329#2,6:296\n339#2,3:303\n342#2,9:307\n361#2:316\n1#3:214\n1399#4:226\n1270#4:230\n1399#4:252\n1270#4:256\n1399#4:277\n1270#4:281\n1399#4:302\n1270#4:306\n*S KotlinDebug\n*F\n+ 1 SemanticsConfiguration.kt\nandroidx/compose/ui/semantics/SemanticsConfiguration\n*L\n48#1:211\n56#1:212\n62#1:213\n90#1:215\n90#1:216,4\n90#1:220,6\n90#1:227,3\n90#1:231,9\n90#1:240\n90#1:241\n112#1:242,4\n112#1:246,6\n112#1:253,3\n112#1:257,9\n112#1:266\n139#1:267,4\n139#1:271,6\n139#1:278,3\n139#1:282,9\n139#1:291\n196#1:292,4\n196#1:296,6\n196#1:303,3\n196#1:307,9\n196#1:316\n90#1:226\n90#1:230\n112#1:252\n112#1:256\n139#1:277\n139#1:281\n196#1:302\n196#1:306\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/semantics/j0<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/compose/ui/semantics/j0<",
            "*>;+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Landroidx/compose/ui/semantics/j0<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Z

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 10
    return-void
.end method


# virtual methods
.method public b(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/semantics/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/semantics/j0<",
            "TT;>;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/ui/semantics/a;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 7
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->g(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 15
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    check-cast v0, Landroidx/compose/ui/semantics/a;

    .line 26
    iget-object v1, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 28
    new-instance v2, Landroidx/compose/ui/semantics/a;

    .line 30
    check-cast p2, Landroidx/compose/ui/semantics/a;

    .line 32
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 35
    move-result-object v3

    .line 36
    if-nez v3, :cond_0

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 41
    move-result-object v3

    .line 42
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 45
    move-result-object p2

    .line 46
    if-nez p2, :cond_1

    .line 48
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 51
    move-result-object p2

    .line 52
    :cond_1
    invoke-direct {v2, v3, p2}, Landroidx/compose/ui/semantics/a;-><init>(Ljava/lang/String;Lkotlin/Function;)V

    .line 55
    invoke-virtual {v1, p1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 61
    invoke-virtual {v0, p1, p2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/j0;->a()Ljava/lang/String;

    .line 67
    move-result-object p2

    .line 68
    if-eqz p2, :cond_4

    .line 70
    iget-object p2, p0, Landroidx/compose/ui/semantics/s;->c:Landroidx/collection/s2;

    .line 72
    if-nez p2, :cond_3

    .line 74
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 77
    move-result-object p2

    .line 78
    iput-object p2, p0, Landroidx/compose/ui/semantics/s;->c:Landroidx/collection/s2;

    .line 80
    :cond_3
    iget-object p2, p0, Landroidx/compose/ui/semantics/s;->c:Landroidx/collection/s2;

    .line 82
    if-eqz p2, :cond_4

    .line 84
    invoke-virtual {p2, p1}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 87
    :cond_4
    return-void
.end method

.method public final c(Landroidx/compose/ui/semantics/s;)V
    .locals 18
    .param p1    # Landroidx/compose/ui/semantics/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    iget-boolean v2, v1, Landroidx/compose/ui/semantics/s;->d:Z

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v2, :cond_0

    .line 10
    iput-boolean v3, v0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 12
    :cond_0
    iget-boolean v2, v1, Landroidx/compose/ui/semantics/s;->e:Z

    .line 14
    if-eqz v2, :cond_1

    .line 16
    iput-boolean v3, v0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 18
    :cond_1
    iget-object v1, v1, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 20
    iget-object v2, v1, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 22
    iget-object v3, v1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 24
    iget-object v1, v1, Landroidx/collection/h3;->a:[J

    .line 26
    array-length v4, v1

    .line 27
    add-int/lit8 v4, v4, -0x2

    .line 29
    if-ltz v4, :cond_8

    .line 31
    const/4 v6, 0x0

    .line 32
    :goto_0
    aget-wide v7, v1, v6

    .line 34
    not-long v9, v7

    .line 35
    const/4 v11, 0x7

    .line 36
    shl-long/2addr v9, v11

    .line 37
    and-long/2addr v9, v7

    .line 38
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 43
    and-long/2addr v9, v11

    .line 44
    cmp-long v9, v9, v11

    .line 46
    if-eqz v9, :cond_7

    .line 48
    sub-int v9, v6, v4

    .line 50
    not-int v9, v9

    .line 51
    ushr-int/lit8 v9, v9, 0x1f

    .line 53
    const/16 v10, 0x8

    .line 55
    rsub-int/lit8 v9, v9, 0x8

    .line 57
    const/4 v11, 0x0

    .line 58
    :goto_1
    if-ge v11, v9, :cond_6

    .line 60
    const-wide/16 v12, 0xff

    .line 62
    and-long/2addr v12, v7

    .line 63
    const-wide/16 v14, 0x80

    .line 65
    cmp-long v12, v12, v14

    .line 67
    if-gez v12, :cond_5

    .line 69
    shl-int/lit8 v12, v6, 0x3

    .line 71
    add-int/2addr v12, v11

    .line 72
    aget-object v13, v2, v12

    .line 74
    aget-object v12, v3, v12

    .line 76
    check-cast v13, Landroidx/compose/ui/semantics/j0;

    .line 78
    iget-object v14, v0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 80
    invoke-virtual {v14, v13}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 83
    move-result v14

    .line 84
    if-nez v14, :cond_2

    .line 86
    iget-object v14, v0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 88
    invoke-virtual {v14, v13, v12}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    instance-of v14, v12, Landroidx/compose/ui/semantics/a;

    .line 94
    if-eqz v14, :cond_5

    .line 96
    iget-object v14, v0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 98
    invoke-virtual {v14, v13}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    move-result-object v14

    .line 102
    const-string v15, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    .line 104
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    check-cast v14, Landroidx/compose/ui/semantics/a;

    .line 109
    iget-object v15, v0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 111
    new-instance v5, Landroidx/compose/ui/semantics/a;

    .line 113
    invoke-virtual {v14}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 116
    move-result-object v16

    .line 117
    if-nez v16, :cond_3

    .line 119
    move-object/from16 v16, v12

    .line 121
    check-cast v16, Landroidx/compose/ui/semantics/a;

    .line 123
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    .line 126
    move-result-object v16

    .line 127
    :cond_3
    move/from16 v17, v10

    .line 129
    move-object/from16 v10, v16

    .line 131
    invoke-virtual {v14}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 134
    move-result-object v14

    .line 135
    if-nez v14, :cond_4

    .line 137
    check-cast v12, Landroidx/compose/ui/semantics/a;

    .line 139
    invoke-virtual {v12}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 142
    move-result-object v14

    .line 143
    :cond_4
    invoke-direct {v5, v10, v14}, Landroidx/compose/ui/semantics/a;-><init>(Ljava/lang/String;Lkotlin/Function;)V

    .line 146
    invoke-virtual {v15, v13, v5}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 149
    goto :goto_3

    .line 150
    :cond_5
    :goto_2
    move/from16 v17, v10

    .line 152
    :goto_3
    shr-long v7, v7, v17

    .line 154
    add-int/lit8 v11, v11, 0x1

    .line 156
    move/from16 v10, v17

    .line 158
    goto :goto_1

    .line 159
    :cond_6
    move v5, v10

    .line 160
    if-ne v9, v5, :cond_8

    .line 162
    :cond_7
    if-eq v6, v4, :cond_8

    .line 164
    add-int/lit8 v6, v6, 0x1

    .line 166
    goto/16 :goto_0

    .line 168
    :cond_8
    return-void
.end method

.method public final e(Landroidx/compose/ui/semantics/j0;)Z
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/semantics/j0<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->g(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/semantics/s;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 13
    check-cast p1, Landroidx/compose/ui/semantics/s;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-boolean v1, p0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 26
    iget-boolean v3, p1, Landroidx/compose/ui/semantics/s;->d:Z

    .line 28
    if-eq v1, v3, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-boolean v1, p0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 33
    iget-boolean p1, p1, Landroidx/compose/ui/semantics/s;->e:Z

    .line 35
    if-eq v1, p1, :cond_4

    .line 37
    return v2

    .line 38
    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/h3;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-boolean v2, p0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 15
    move-result v0

    .line 16
    iget-boolean v1, p0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 18
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    return v1
.end method

.method public final i()Z
    .locals 15

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    iget-object v1, v0, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 5
    iget-object v2, v0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 7
    iget-object v0, v0, Landroidx/collection/h3;->a:[J

    .line 9
    array-length v3, v0

    .line 10
    add-int/lit8 v3, v3, -0x2

    .line 12
    const/4 v4, 0x0

    .line 13
    if-ltz v3, :cond_3

    .line 15
    move v5, v4

    .line 16
    :goto_0
    aget-wide v6, v0, v5

    .line 18
    not-long v8, v6

    .line 19
    const/4 v10, 0x7

    .line 20
    shl-long/2addr v8, v10

    .line 21
    and-long/2addr v8, v6

    .line 22
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    and-long/2addr v8, v10

    .line 28
    cmp-long v8, v8, v10

    .line 30
    if-eqz v8, :cond_2

    .line 32
    sub-int v8, v5, v3

    .line 34
    not-int v8, v8

    .line 35
    ushr-int/lit8 v8, v8, 0x1f

    .line 37
    const/16 v9, 0x8

    .line 39
    rsub-int/lit8 v8, v8, 0x8

    .line 41
    move v10, v4

    .line 42
    :goto_1
    if-ge v10, v8, :cond_1

    .line 44
    const-wide/16 v11, 0xff

    .line 46
    and-long/2addr v11, v6

    .line 47
    const-wide/16 v13, 0x80

    .line 49
    cmp-long v11, v11, v13

    .line 51
    if-gez v11, :cond_0

    .line 53
    shl-int/lit8 v11, v5, 0x3

    .line 55
    add-int/2addr v11, v10

    .line 56
    aget-object v12, v1, v11

    .line 58
    aget-object v11, v2, v11

    .line 60
    check-cast v12, Landroidx/compose/ui/semantics/j0;

    .line 62
    invoke-virtual {v12}, Landroidx/compose/ui/semantics/j0;->e()Z

    .line 65
    move-result v11

    .line 66
    if-eqz v11, :cond_0

    .line 68
    const/4 v0, 0x1

    .line 69
    return v0

    .line 70
    :cond_0
    shr-long/2addr v6, v9

    .line 71
    add-int/lit8 v10, v10, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    if-ne v8, v9, :cond_3

    .line 76
    :cond_2
    if-eq v5, v3, :cond_3

    .line 78
    add-int/lit8 v5, v5, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    return v4
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "Landroidx/compose/ui/semantics/j0<",
            "*>;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->b:Ljava/util/Map;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 7
    invoke-virtual {v0}, Landroidx/collection/h3;->e()Ljava/util/Map;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/semantics/s;->b:Ljava/util/Map;

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public final j()Landroidx/compose/ui/semantics/s;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/semantics/s;

    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/semantics/s;-><init>()V

    .line 6
    iget-boolean v1, p0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 8
    iput-boolean v1, v0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 10
    iget-boolean v1, p0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 12
    iput-boolean v1, v0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 14
    iget-object v1, v0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 16
    iget-object v2, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 18
    invoke-virtual {v1, v2}, Landroidx/collection/r2;->g0(Landroidx/collection/h3;)V

    .line 21
    return-object v0
.end method

.method public final l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/ui/semantics/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/semantics/j0<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    const-string v2, "Key not present: "

    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    const-string p1, " - consider getOrElse or getOrNull"

    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw v0
.end method

.method public final m()Landroidx/collection/j3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/j3<",
            "Landroidx/compose/ui/semantics/j0<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->c:Landroidx/collection/s2;

    .line 3
    return-object v0
.end method

.method public final n(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/semantics/j0<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    :cond_0
    return-object p1
.end method

.method public final o(Landroidx/compose/ui/semantics/j0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 1
    .param p1    # Landroidx/compose/ui/semantics/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/semantics/j0<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    :cond_0
    return-object p1
.end method

.method public final q()Landroidx/collection/r2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/semantics/j0<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 3
    return v0
.end method

.method public final t()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 19
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    iget-boolean v2, v0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 10
    const-string v3, ", "

    .line 12
    if-eqz v2, :cond_0

    .line 14
    const-string v2, "mergeDescendants=true"

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    move-object v2, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v2, ""

    .line 23
    :goto_0
    iget-boolean v4, v0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 25
    if-eqz v4, :cond_1

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    const-string v2, "isClearingSemantics=true"

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-object v2, v3

    .line 36
    :cond_1
    iget-object v4, v0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 38
    iget-object v5, v4, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 40
    iget-object v6, v4, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 42
    iget-object v4, v4, Landroidx/collection/h3;->a:[J

    .line 44
    array-length v7, v4

    .line 45
    add-int/lit8 v7, v7, -0x2

    .line 47
    if-ltz v7, :cond_5

    .line 49
    const/4 v8, 0x0

    .line 50
    move v9, v8

    .line 51
    :goto_1
    aget-wide v10, v4, v9

    .line 53
    not-long v12, v10

    .line 54
    const/4 v14, 0x7

    .line 55
    shl-long/2addr v12, v14

    .line 56
    and-long/2addr v12, v10

    .line 57
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 62
    and-long/2addr v12, v14

    .line 63
    cmp-long v12, v12, v14

    .line 65
    if-eqz v12, :cond_4

    .line 67
    sub-int v12, v9, v7

    .line 69
    not-int v12, v12

    .line 70
    ushr-int/lit8 v12, v12, 0x1f

    .line 72
    const/16 v13, 0x8

    .line 74
    rsub-int/lit8 v12, v12, 0x8

    .line 76
    move v14, v8

    .line 77
    :goto_2
    if-ge v14, v12, :cond_3

    .line 79
    const-wide/16 v15, 0xff

    .line 81
    and-long/2addr v15, v10

    .line 82
    const-wide/16 v17, 0x80

    .line 84
    cmp-long v15, v15, v17

    .line 86
    if-gez v15, :cond_2

    .line 88
    shl-int/lit8 v15, v9, 0x3

    .line 90
    add-int/2addr v15, v14

    .line 91
    aget-object v16, v5, v15

    .line 93
    aget-object v15, v6, v15

    .line 95
    check-cast v16, Landroidx/compose/ui/semantics/j0;

    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/j0;->c()Ljava/lang/String;

    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    const-string v2, " : "

    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    move-object v2, v3

    .line 116
    :cond_2
    shr-long/2addr v10, v13

    .line 117
    add-int/lit8 v14, v14, 0x1

    .line 119
    goto :goto_2

    .line 120
    :cond_3
    if-ne v12, v13, :cond_5

    .line 122
    :cond_4
    if-eq v9, v7, :cond_5

    .line 124
    add-int/lit8 v9, v9, 0x1

    .line 126
    goto :goto_1

    .line 127
    :cond_5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 129
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    const/4 v3, 0x0

    .line 133
    invoke-static {v0, v3}, Landroidx/compose/ui/platform/q2;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    const-string v3, "{ "

    .line 142
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    const-string v1, " }"

    .line 150
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    move-result-object v1

    .line 157
    return-object v1
.end method

.method public final w(Landroidx/compose/ui/semantics/s;)V
    .locals 14
    .param p1    # Landroidx/compose/ui/semantics/s;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 3
    iget-object v0, p1, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 5
    iget-object v1, p1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 7
    iget-object p1, p1, Landroidx/collection/h3;->a:[J

    .line 9
    array-length v2, p1

    .line 10
    add-int/lit8 v2, v2, -0x2

    .line 12
    if-ltz v2, :cond_3

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    :goto_0
    aget-wide v5, p1, v4

    .line 18
    not-long v7, v5

    .line 19
    const/4 v9, 0x7

    .line 20
    shl-long/2addr v7, v9

    .line 21
    and-long/2addr v7, v5

    .line 22
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 27
    and-long/2addr v7, v9

    .line 28
    cmp-long v7, v7, v9

    .line 30
    if-eqz v7, :cond_2

    .line 32
    sub-int v7, v4, v2

    .line 34
    not-int v7, v7

    .line 35
    ushr-int/lit8 v7, v7, 0x1f

    .line 37
    const/16 v8, 0x8

    .line 39
    rsub-int/lit8 v7, v7, 0x8

    .line 41
    move v9, v3

    .line 42
    :goto_1
    if-ge v9, v7, :cond_1

    .line 44
    const-wide/16 v10, 0xff

    .line 46
    and-long/2addr v10, v5

    .line 47
    const-wide/16 v12, 0x80

    .line 49
    cmp-long v10, v10, v12

    .line 51
    if-gez v10, :cond_0

    .line 53
    shl-int/lit8 v10, v4, 0x3

    .line 55
    add-int/2addr v10, v9

    .line 56
    aget-object v11, v0, v10

    .line 58
    aget-object v10, v1, v10

    .line 60
    check-cast v11, Landroidx/compose/ui/semantics/j0;

    .line 62
    iget-object v12, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 64
    invoke-virtual {v12, v11}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object v12

    .line 68
    const-string v13, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>"

    .line 70
    invoke-static {v11, v13}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    invoke-virtual {v11, v12, v10}, Landroidx/compose/ui/semantics/j0;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object v10

    .line 77
    if-eqz v10, :cond_0

    .line 79
    iget-object v12, p0, Landroidx/compose/ui/semantics/s;->a:Landroidx/collection/r2;

    .line 81
    invoke-virtual {v12, v11, v10}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    :cond_0
    shr-long/2addr v5, v8

    .line 85
    add-int/lit8 v9, v9, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    if-ne v7, v8, :cond_3

    .line 90
    :cond_2
    if-eq v4, v2, :cond_3

    .line 92
    add-int/lit8 v4, v4, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    return-void
.end method

.method public final x(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/semantics/s;->e:Z

    .line 3
    return-void
.end method

.method public final z(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/semantics/s;->d:Z

    .line 3
    return-void
.end method
