.class public final Landroidx/activity/result/o;
.super Ljava/lang/Object;
.source "PickVisualMediaRequest.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/activity/result/o$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0001\u0006B\t\u0008\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R*\u0010\u000c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR*\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R*\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR*\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c8\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u000e\u0010\u001f\"\u0004\u0008 \u0010!R*\u0010%\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0016\u001a\u0004\u0008#\u0010\u0018\"\u0004\u0008$\u0010\u001aR*\u0010+\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020&8\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010\'\u001a\u0004\u0008\u0006\u0010(\"\u0004\u0008)\u0010*R.\u00101\u001a\u0004\u0018\u00010,2\u0008\u0010\u0005\u001a\u0004\u0018\u00010,8\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010-\u001a\u0004\u0008\u001d\u0010.\"\u0004\u0008/\u00100\u00a8\u00062"
    }
    d2 = {
        "Landroidx/activity/result/o;",
        "",
        "<init>",
        "()V",
        "Lb/b$j$h;",
        "value",
        "a",
        "Lb/b$j$h;",
        "e",
        "()Lb/b$j$h;",
        "m",
        "(Lb/b$j$h;)V",
        "mediaType",
        "",
        "b",
        "I",
        "c",
        "()I",
        "k",
        "(I)V",
        "maxItems",
        "",
        "Z",
        "g",
        "()Z",
        "n",
        "(Z)V",
        "isOrderedSelection",
        "Lb/b$j$b;",
        "d",
        "Lb/b$j$b;",
        "()Lb/b$j$b;",
        "j",
        "(Lb/b$j$b;)V",
        "defaultTab",
        "f",
        "i",
        "isCustomAccentColorApplied",
        "",
        "J",
        "()J",
        "h",
        "(J)V",
        "accentColor",
        "Lb/b$j$e;",
        "Lb/b$j$e;",
        "()Lb/b$j$e;",
        "l",
        "(Lb/b$j$e;)V",
        "mediaCapabilitiesForTranscoding",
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


# instance fields
.field private a:Lb/b$j$h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:Z

.field private d:Lb/b$j$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:J

.field private g:Lb/b$j$e;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lb/b$j$c;->a:Lb/b$j$c;

    .line 6
    iput-object v0, p0, Landroidx/activity/result/o;->a:Lb/b$j$h;

    .line 8
    sget-object v0, Lb/b$i;->b:Lb/b$i$a;

    .line 10
    invoke-virtual {v0}, Lb/b$i$a;->a()I

    .line 13
    move-result v0

    .line 14
    iput v0, p0, Landroidx/activity/result/o;->b:I

    .line 16
    sget-object v0, Lb/b$j$b$b;->a:Lb/b$j$b$b;

    .line 18
    iput-object v0, p0, Landroidx/activity/result/o;->d:Lb/b$j$b;

    .line 20
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/activity/result/o;->f:J

    .line 3
    return-wide v0
.end method

.method public final b()Lb/b$j$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/o;->d:Lb/b$j$b;

    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/activity/result/o;->b:I

    .line 3
    return v0
.end method

.method public final d()Lb/b$j$e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/o;->g:Lb/b$j$e;

    .line 3
    return-object v0
.end method

.method public final e()Lb/b$j$h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/result/o;->a:Lb/b$j$h;

    .line 3
    return-object v0
.end method

.method public final f()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/activity/result/o;->e:Z

    .line 3
    return v0
.end method

.method public final g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/activity/result/o;->c:Z

    .line 3
    return v0
.end method

.method public final h(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/activity/result/o;->f:J

    .line 3
    return-void
.end method

.method public final i(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/activity/result/o;->e:Z

    .line 3
    return-void
.end method

.method public final j(Lb/b$j$b;)V
    .locals 1
    .param p1    # Lb/b$j$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/activity/result/o;->d:Lb/b$j$b;

    .line 8
    return-void
.end method

.method public final k(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/activity/result/o;->b:I

    .line 3
    return-void
.end method

.method public final l(Lb/b$j$e;)V
    .locals 0
    .param p1    # Lb/b$j$e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/activity/result/o;->g:Lb/b$j$e;

    .line 3
    return-void
.end method

.method public final m(Lb/b$j$h;)V
    .locals 1
    .param p1    # Lb/b$j$h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/activity/result/o;->a:Lb/b$j$h;

    .line 8
    return-void
.end method

.method public final n(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/activity/result/o;->c:Z

    .line 3
    return-void
.end method
