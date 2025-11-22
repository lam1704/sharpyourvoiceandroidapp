package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.thread.*;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.remote.ThreadApiService;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ThreadRepository {

    private final ThreadApiService threadApiService;

    public ThreadRepository() {
        threadApiService = RetrofitClient.getClient().create(ThreadApiService.class);
    }

    public LiveData<DataResponse<List<GetAllThreadsDTO>>> getAllThreads() {
        final MutableLiveData<DataResponse<List<GetAllThreadsDTO>>> data = new MutableLiveData<>();
        threadApiService.getAllThreads().enqueue(new Callback<DataResponse<List<GetAllThreadsDTO>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetAllThreadsDTO>>> call, Response<DataResponse<List<GetAllThreadsDTO>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetAllThreadsDTO>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetThreadByIdDTO>> getThreadById(int id) {
        final MutableLiveData<DataResponse<GetThreadByIdDTO>> data = new MutableLiveData<>();
        threadApiService.getThreadById(id).enqueue(new Callback<DataResponse<GetThreadByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetThreadByIdDTO>> call, Response<DataResponse<GetThreadByIdDTO>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetThreadByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<CreateThreadDTO>> createThread(CreateThreadDTO createThreadDto) {
        final MutableLiveData<DataResponse<CreateThreadDTO>> data = new MutableLiveData<>();
        threadApiService.createThread(createThreadDto).enqueue(new Callback<DataResponse<CreateThreadDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<CreateThreadDTO>> call, Response<DataResponse<CreateThreadDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<CreateThreadDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<UpdateThreadDTO>> updateThread(UpdateThreadDTO updateThreadDto) {
        final MutableLiveData<DataResponse<UpdateThreadDTO>> data = new MutableLiveData<>();
        threadApiService.updateThread(updateThreadDto).enqueue(new Callback<DataResponse<UpdateThreadDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<UpdateThreadDTO>> call, Response<DataResponse<UpdateThreadDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<UpdateThreadDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> deleteThread(int id) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        threadApiService.deleteThread(id).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetReplyByIdDTO>> getReplyById(int id) {
        final MutableLiveData<DataResponse<GetReplyByIdDTO>> data = new MutableLiveData<>();
        threadApiService.getReplyById(id).enqueue(new Callback<DataResponse<GetReplyByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetReplyByIdDTO>> call, Response<DataResponse<GetReplyByIdDTO>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetReplyByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }


    public LiveData<DataResponse<CreateReplyDTO>> createReply(CreateReplyDTO createReplyDto) {
        final MutableLiveData<DataResponse<CreateReplyDTO>> data = new MutableLiveData<>();
        threadApiService.createReply(createReplyDto).enqueue(new Callback<DataResponse<CreateReplyDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<CreateReplyDTO>> call, Response<DataResponse<CreateReplyDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<CreateReplyDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<UpdateReplyDTO>> updateReply(UpdateReplyDTO updateReplyDto) {
        final MutableLiveData<DataResponse<UpdateReplyDTO>> data = new MutableLiveData<>();
        threadApiService.updateReply(updateReplyDto).enqueue(new Callback<DataResponse<UpdateReplyDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<UpdateReplyDTO>> call, Response<DataResponse<UpdateReplyDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<UpdateReplyDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> deleteReply(int id) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        threadApiService.deleteReply(id).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetThreadVoteDTO>> getThreadVote(int threadId, String userId) {
        final MutableLiveData<DataResponse<GetThreadVoteDTO>> data = new MutableLiveData<>();
        threadApiService.getThreadVote(threadId, userId).enqueue(new Callback<DataResponse<GetThreadVoteDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetThreadVoteDTO>> call, Response<DataResponse<GetThreadVoteDTO>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetThreadVoteDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<AddThreadVoteDTO>> addThreadVote(AddThreadVoteDTO addThreadVoteDto) {
        final MutableLiveData<DataResponse<AddThreadVoteDTO>> data = new MutableLiveData<>();
        threadApiService.addThreadVote(addThreadVoteDto).enqueue(new Callback<DataResponse<AddThreadVoteDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<AddThreadVoteDTO>> call, Response<DataResponse<AddThreadVoteDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<AddThreadVoteDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<UpdateThreadVoteDTO>> updateThreadVote(UpdateThreadVoteDTO updateThreadVoteDto) {
        final MutableLiveData<DataResponse<UpdateThreadVoteDTO>> data = new MutableLiveData<>();
        threadApiService.updateThreadVote(updateThreadVoteDto).enqueue(new Callback<DataResponse<UpdateThreadVoteDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<UpdateThreadVoteDTO>> call, Response<DataResponse<UpdateThreadVoteDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<UpdateThreadVoteDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<AddReplyVoteDTO>> addReplyVote(AddReplyVoteDTO addReplyVoteDto) {
        final MutableLiveData<DataResponse<AddReplyVoteDTO>> data = new MutableLiveData<>();
        threadApiService.addReplyVote(addReplyVoteDto).enqueue(new Callback<DataResponse<AddReplyVoteDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<AddReplyVoteDTO>> call, Response<DataResponse<AddReplyVoteDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<AddReplyVoteDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}

