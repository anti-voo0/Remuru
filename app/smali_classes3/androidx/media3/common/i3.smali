.class public final synthetic Landroidx/media3/common/i3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/b0$a;


# instance fields
.field public final synthetic a:Landroidx/media3/common/g4$h;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/g4$h;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/i3;->a:Landroidx/media3/common/g4$h;

    .line 6
    iput p2, p0, Landroidx/media3/common/i3;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/i3;->a:Landroidx/media3/common/g4$h;

    .line 3
    iget v1, p0, Landroidx/media3/common/i3;->b:I

    .line 5
    check-cast p1, Landroidx/media3/common/m1$g;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/media3/common/g4;->C3(Landroidx/media3/common/g4$h;ILandroidx/media3/common/m1$g;)V

    .line 10
    return-void
.end method
