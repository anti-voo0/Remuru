.class public Lib/b;
.super Ljava/lang/Object;
.source "DefaultHandlerFactory.java"

# interfaces
.implements Lib/d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/sand/server/http/query/f;)Lib/c;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Lib/a;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object p1
.end method
