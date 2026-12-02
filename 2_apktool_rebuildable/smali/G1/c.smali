.class public final synthetic LG1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/c;->a:Ljava/lang/String;

    iput-object p2, p0, LG1/c;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    sget-object v0, LG1/e;->a:LX1/g;

    iget-object v0, p0, LG1/c;->a:Ljava/lang/String;

    iget-object v1, p0, LG1/c;->b:Ljava/lang/String;

    invoke-static {v0, v1}, LG1/e;->b(Ljava/lang/String;Ljava/lang/String;)LG1/d;

    move-result-object v0

    return-object v0
.end method
