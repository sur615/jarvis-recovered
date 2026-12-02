.class public final Ld0/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld0/M;


# instance fields
.field public final synthetic b:Ld0/t;


# direct methods
.method public constructor <init>(Ld0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld0/D;->b:Ld0/t;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Ld0/D;->b:Ld0/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
