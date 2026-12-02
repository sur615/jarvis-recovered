.class public final Lt2/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/t;


# static fields
.field public static final b:Lt2/P;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt2/P;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lt2/P;->b:Lt2/P;

    return-void
.end method


# virtual methods
.method public final g()Lb2/i;
    .locals 1

    sget-object v0, Lb2/j;->b:Lb2/j;

    return-object v0
.end method
