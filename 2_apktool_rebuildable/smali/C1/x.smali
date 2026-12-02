.class public final LC1/x;
.super LS2/a;
.source "SourceFile"


# static fields
.field public static final a:LC1/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LC1/x;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LC1/x;->a:LC1/x;

    return-void
.end method
