.class public abstract LB2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LZ/p;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LZ/p;

    const-string v1, "NO_OWNER"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, LB2/e;->a:LZ/p;

    return-void
.end method

.method public static a()LB2/d;
    .locals 2

    new-instance v0, LB2/d;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LB2/d;-><init>(Z)V

    return-object v0
.end method
