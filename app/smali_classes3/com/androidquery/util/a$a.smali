.class final Lcom/androidquery/util/a$a;
.super Ljava/lang/Object;
.source "AQUtility.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/androidquery/util/a;->K(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:[Ljava/lang/Class;

.field final synthetic d:[Ljava/lang/Object;


# direct methods
.method constructor <init>(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/androidquery/util/a$a;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lcom/androidquery/util/a$a;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/androidquery/util/a$a;->c:[Ljava/lang/Class;

    .line 7
    iput-object p4, p0, Lcom/androidquery/util/a$a;->d:[Ljava/lang/Object;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/androidquery/util/a$a;->a:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Lcom/androidquery/util/a$a;->b:Ljava/lang/String;

    .line 5
    iget-object v4, p0, Lcom/androidquery/util/a$a;->c:[Ljava/lang/Class;

    .line 7
    iget-object v5, p0, Lcom/androidquery/util/a$a;->d:[Ljava/lang/Object;

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/androidquery/util/a;->C(Ljava/lang/Object;Ljava/lang/String;ZZ[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-void
.end method
