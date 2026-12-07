.class Landroidx/core/view/j1$b;
.super Ljava/lang/Object;
.source "ScrollFeedbackProviderCompat.java"

# interfaces
.implements Landroidx/core/view/j1$d;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x23
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/view/ScrollFeedbackProvider;


# direct methods
.method constructor <init>(Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Landroid/view/ScrollFeedbackProvider;->createProvider(Landroid/view/View;)Landroid/view/ScrollFeedbackProvider;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/core/view/j1$b;->a:Landroid/view/ScrollFeedbackProvider;

    .line 10
    return-void
.end method


# virtual methods
.method public a(IIIZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/j1$b;->a:Landroid/view/ScrollFeedbackProvider;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroid/view/ScrollFeedbackProvider;->onScrollLimit(IIIZ)V

    .line 6
    return-void
.end method

.method public b(IIII)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/j1$b;->a:Landroid/view/ScrollFeedbackProvider;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroid/view/ScrollFeedbackProvider;->onScrollProgress(IIII)V

    .line 6
    return-void
.end method

.method public c(III)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/j1$b;->a:Landroid/view/ScrollFeedbackProvider;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroid/view/ScrollFeedbackProvider;->onSnapToItem(III)V

    .line 6
    return-void
.end method
