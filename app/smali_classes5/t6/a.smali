.class public final Lt6/a;
.super Ljava/lang/Object;
.source "BuildConfig.java"


# static fields
.field public static final a:Z

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "com.google.firebase.installations.interop"

    sput-object v0, Lt6/a;->b:Ljava/lang/String;

    const-string v0, "release"

    sput-object v0, Lt6/a;->c:Ljava/lang/String;

    const-string v0, "17.2.0"

    sput-object v0, Lt6/a;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
