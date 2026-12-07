.class public final synthetic Lcoil3/gif/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lcoil3/gif/f;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$BooleanRef;


# direct methods
.method public synthetic constructor <init>(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/gif/e;->a:Lcoil3/gif/f;

    .line 6
    iput-object p2, p0, Lcoil3/gif/e;->b:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/e;->a:Lcoil3/gif/f;

    .line 3
    iget-object v1, p0, Lcoil3/gif/e;->b:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 5
    invoke-static {v0, v1}, Lcoil3/gif/f;->b(Lcoil3/gif/f;Lkotlin/jvm/internal/Ref$BooleanRef;)Landroid/graphics/drawable/Drawable;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
