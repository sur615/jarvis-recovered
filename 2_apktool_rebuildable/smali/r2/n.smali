.class public final Lr2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/g;
.implements Lr2/d;


# instance fields
.field public final a:Lr2/g;


# direct methods
.method public constructor <init>(Lr2/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/n;->a:Lr2/g;

    return-void
.end method


# virtual methods
.method public final a(I)Lr2/g;
    .locals 3

    const/16 v0, 0xc

    if-lt p1, v0, :cond_0

    sget-object p1, Lr2/e;->a:Lr2/e;

    goto :goto_0

    :cond_0
    new-instance v1, Lr2/m;

    iget-object v2, p0, Lr2/n;->a:Lr2/g;

    invoke-direct {v1, v2, p1, v0}, Lr2/m;-><init>(Lr2/g;II)V

    move-object p1, v1

    :goto_0
    return-object p1
.end method

.method public final b()Lr2/g;
    .locals 0

    return-object p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, Lr2/b;

    invoke-direct {v0, p0}, Lr2/b;-><init>(Lr2/n;)V

    return-object v0
.end method
