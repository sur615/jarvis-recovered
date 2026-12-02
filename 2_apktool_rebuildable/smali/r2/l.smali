.class public final Lr2/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ll2/a;


# instance fields
.field public final synthetic b:Ls2/c;


# direct methods
.method public constructor <init>(Ls2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/l;->b:Ls2/c;

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    iget-object v0, p0, Lr2/l;->b:Ls2/c;

    new-instance v1, Ls2/b;

    invoke-direct {v1, v0}, Ls2/b;-><init>(Ls2/c;)V

    return-object v1
.end method
