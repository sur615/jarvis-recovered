.class public abstract LP2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LQ2/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LQ2/k;->e:LQ2/k;

    const-string v0, "000000ffff"

    invoke-static {v0}, LU0/e;->j(Ljava/lang/String;)LQ2/k;

    move-result-object v0

    sput-object v0, LP2/b;->a:LQ2/k;

    return-void
.end method
