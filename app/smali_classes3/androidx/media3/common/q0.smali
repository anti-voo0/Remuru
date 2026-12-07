.class public final synthetic Landroidx/media3/common/q0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/g4$g;


# instance fields
.field public final synthetic b:Landroidx/media3/common/m1;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/m1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/q0;->b:Landroidx/media3/common/m1;

    .line 6
    return-void
.end method


# virtual methods
.method public final get()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/q0;->b:Landroidx/media3/common/m1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/m1;->m2()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
