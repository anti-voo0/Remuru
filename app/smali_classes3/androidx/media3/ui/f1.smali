.class public final synthetic Landroidx/media3/ui/f1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/ui/g1$a;


# instance fields
.field public final synthetic a:Landroidx/media3/common/m1;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/m1;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/ui/f1;->a:Landroidx/media3/common/m1;

    .line 6
    iput p2, p0, Landroidx/media3/ui/f1;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final a(ZLjava/util/Map;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/f1;->a:Landroidx/media3/common/m1;

    .line 3
    iget v1, p0, Landroidx/media3/ui/f1;->b:I

    .line 5
    invoke-static {v0, v1, p1, p2}, Landroidx/media3/ui/g1;->a(Landroidx/media3/common/m1;IZLjava/util/Map;)V

    .line 8
    return-void
.end method
