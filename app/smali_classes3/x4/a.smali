.class public final Lx4/a;
.super Ljava/lang/Object;
.source "ErrorsMessages.java"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ONE_DAY_PICKER DOES NOT SUPPORT MULTIPLE DAYS, USE setDate() METHOD INSTEAD"

    sput-object v0, Lx4/a;->a:Ljava/lang/String;

    const-string v0, "SET DATE EXCEEDS THE MINIMUM DATE"

    sput-object v0, Lx4/a;->b:Ljava/lang/String;

    const-string v0, "SET DATE EXCEEDS THE MAXIMUM DATE"

    sput-object v0, Lx4/a;->c:Ljava/lang/String;

    const-string v0, "RANGE_PICKER ACCEPTS ONLY CONTINUOUS LIST OF CALENDARS"

    sput-object v0, Lx4/a;->d:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
