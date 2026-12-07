.class public Landroidx/core/app/w$c;
.super Ljava/lang/Object;
.source "NotificationChannelGroupCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field final a:Landroidx/core/app/w;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/core/app/w;

    .line 6
    invoke-direct {v0, p1}, Landroidx/core/app/w;-><init>(Ljava/lang/String;)V

    .line 9
    iput-object v0, p0, Landroidx/core/app/w$c;->a:Landroidx/core/app/w;

    .line 11
    return-void
.end method


# virtual methods
.method public a()Landroidx/core/app/w;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w$c;->a:Landroidx/core/app/w;

    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;)Landroidx/core/app/w$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w$c;->a:Landroidx/core/app/w;

    .line 3
    iput-object p1, v0, Landroidx/core/app/w;->c:Ljava/lang/String;

    .line 5
    return-object p0
.end method

.method public c(Ljava/lang/CharSequence;)Landroidx/core/app/w$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/w$c;->a:Landroidx/core/app/w;

    .line 3
    iput-object p1, v0, Landroidx/core/app/w;->b:Ljava/lang/CharSequence;

    .line 5
    return-object p0
.end method
