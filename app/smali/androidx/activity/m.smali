.class public final Landroidx/activity/m;
.super Ljava/lang/Object;
.source "BackEventCompat.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/activity/m$a;,
        Landroidx/activity/m$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0018\u0000 \u00122\u00020\u0001:\u0002\u001d\u0019B5\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bB\u0011\u0008\u0017\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\n\u0010\u000eB\u0011\u0008\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\n\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001a\u001a\u0004\u0008\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\u001a\u001a\u0004\u0008\u001d\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010 \u001a\u0004\u0008\u001f\u0010!R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\"\u001a\u0004\u0008\u0019\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/activity/m;",
        "",
        "",
        "touchX",
        "touchY",
        "progress",
        "",
        "swipeEdge",
        "",
        "frameTimeMillis",
        "<init>",
        "(FFFIJ)V",
        "Landroid/window/BackEvent;",
        "backEvent",
        "(Landroid/window/BackEvent;)V",
        "Landroidx/navigationevent/b;",
        "navigationEvent",
        "(Landroidx/navigationevent/b;)V",
        "f",
        "()Landroid/window/BackEvent;",
        "g",
        "()Landroidx/navigationevent/b;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "F",
        "d",
        "()F",
        "b",
        "e",
        "c",
        "I",
        "()I",
        "J",
        "()J",
        "activity"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final f:Landroidx/activity/m$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final g:I = 0x0

.field public static final h:I = 0x1

.field public static final i:I = 0x2


# instance fields
.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:I

.field private final e:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/activity/m$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/activity/m;->f:Landroidx/activity/m$a;

    .line 8
    return-void
.end method

.method public constructor <init>(FFFI)V
    .locals 9
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const/16 v7, 0x10

    const/4 v8, 0x0

    const-wide/16 v5, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v8}, Landroidx/activity/m;-><init>(FFFIJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(FFFIJ)V
    .locals 0
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/activity/m;->a:F

    .line 4
    iput p2, p0, Landroidx/activity/m;->b:F

    .line 5
    iput p3, p0, Landroidx/activity/m;->c:F

    .line 6
    iput p4, p0, Landroidx/activity/m;->d:I

    .line 7
    iput-wide p5, p0, Landroidx/activity/m;->e:J

    return-void
.end method

.method public synthetic constructor <init>(FFFIJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    .prologue
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_0

    const-wide/16 p5, 0x0

    :cond_0
    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move-wide v5, p5

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/activity/m;-><init>(FFFIJ)V

    return-void
.end method

.method public constructor <init>(Landroid/window/BackEvent;)V
    .locals 8
    .param p1    # Landroid/window/BackEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .prologue
    const-string v0, "backEvent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-static {p1}, Landroidx/activity/d;->a(Landroid/window/BackEvent;)F

    move-result v2

    .line 10
    invoke-static {p1}, Landroidx/activity/e;->a(Landroid/window/BackEvent;)F

    move-result v3

    .line 11
    invoke-static {p1}, Landroidx/activity/f;->a(Landroid/window/BackEvent;)F

    move-result v4

    .line 12
    invoke-static {p1}, Landroidx/activity/g;->a(Landroid/window/BackEvent;)I

    move-result v5

    .line 13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x24

    if-lt v0, v1, :cond_0

    invoke-static {p1}, Landroidx/activity/h;->a(Landroid/window/BackEvent;)J

    move-result-wide v0

    :goto_0
    move-wide v6, v0

    move-object v1, p0

    goto :goto_1

    :cond_0
    const-wide/16 v0, 0x0

    goto :goto_0

    .line 14
    :goto_1
    invoke-direct/range {v1 .. v7}, Landroidx/activity/m;-><init>(FFFIJ)V

    return-void
.end method

.method public constructor <init>(Landroidx/navigationevent/b;)V
    .locals 8
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "navigationEvent"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {p1}, Landroidx/navigationevent/b;->d()F

    move-result v2

    .line 16
    invoke-virtual {p1}, Landroidx/navigationevent/b;->e()F

    move-result v3

    .line 17
    invoke-virtual {p1}, Landroidx/navigationevent/b;->b()F

    move-result v4

    .line 18
    invoke-virtual {p1}, Landroidx/navigationevent/b;->c()I

    move-result v5

    .line 19
    invoke-virtual {p1}, Landroidx/navigationevent/b;->a()J

    move-result-wide v6

    move-object v1, p0

    .line 20
    invoke-direct/range {v1 .. v7}, Landroidx/activity/m;-><init>(FFFIJ)V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/activity/m;->e:J

    .line 3
    return-wide v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/activity/m;->c:F

    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/activity/m;->d:I

    .line 3
    return v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/activity/m;->a:F

    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/activity/m;->b:F

    .line 3
    return v0
.end method

.method public final f()Landroid/window/BackEvent;
    .locals 8
    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x24

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {}, Landroidx/activity/k;->a()V

    .line 10
    iget v2, p0, Landroidx/activity/m;->a:F

    .line 12
    iget v3, p0, Landroidx/activity/m;->b:F

    .line 14
    iget v4, p0, Landroidx/activity/m;->c:F

    .line 16
    iget v5, p0, Landroidx/activity/m;->d:I

    .line 18
    iget-wide v6, p0, Landroidx/activity/m;->e:J

    .line 20
    invoke-static/range {v2 .. v7}, Landroidx/activity/i;->a(FFFIJ)Landroid/window/BackEvent;

    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    invoke-static {}, Landroidx/activity/k;->a()V

    .line 28
    iget v0, p0, Landroidx/activity/m;->a:F

    .line 30
    iget v1, p0, Landroidx/activity/m;->b:F

    .line 32
    iget v2, p0, Landroidx/activity/m;->c:F

    .line 34
    iget v3, p0, Landroidx/activity/m;->d:I

    .line 36
    invoke-static {v0, v1, v2, v3}, Landroidx/activity/j;->a(FFFI)Landroid/window/BackEvent;

    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public final g()Landroidx/navigationevent/b;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v3, p0, Landroidx/activity/m;->a:F

    .line 3
    iget v4, p0, Landroidx/activity/m;->b:F

    .line 5
    iget v2, p0, Landroidx/activity/m;->c:F

    .line 7
    iget v1, p0, Landroidx/activity/m;->d:I

    .line 9
    iget-wide v5, p0, Landroidx/activity/m;->e:J

    .line 11
    new-instance v0, Landroidx/navigationevent/b;

    .line 13
    invoke-direct/range {v0 .. v6}, Landroidx/navigationevent/b;-><init>(IFFFJ)V

    .line 16
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "BackEventCompat(touchX="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/activity/m;->a:F

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", touchY="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/activity/m;->b:F

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", progress="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Landroidx/activity/m;->c:F

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", swipeEdge="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/activity/m;->d:I

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", frameTimeMillis="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-wide v1, p0, Landroidx/activity/m;->e:J

    .line 50
    const/16 v3, 0x29

    .line 52
    invoke-static {v0, v1, v2, v3}, Landroidx/activity/l;->a(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method
