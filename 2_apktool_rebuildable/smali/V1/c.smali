.class public final LV1/c;
.super LS2/a;
.source "SourceFile"


# static fields
.field public static final a:LV1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LV1/c;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LV1/c;->a:LV1/c;

    return-void
.end method
