.class public abstract Lz1/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LX1/g;

.field public static final b:LX1/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LG1/b;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    sput-object v1, Lz1/f;->a:LX1/g;

    new-instance v0, LG1/b;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, LG1/b;-><init>(I)V

    new-instance v1, LX1/g;

    invoke-direct {v1, v0}, LX1/g;-><init>(Lk2/a;)V

    sput-object v1, Lz1/f;->b:LX1/g;

    return-void
.end method
