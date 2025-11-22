package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.thread.*;
import com.project.sharpyourvoice.repository.ThreadRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class ThreadViewModel extends AndroidViewModel {

    private final ThreadRepository threadRepository;

    public ThreadViewModel(@NonNull Application application) {
        super(application);
        this.threadRepository = new ThreadRepository();
    }

    public LiveData<DataResponse<List<GetAllThreadsDTO>>> getAllThreads() {
        return threadRepository.getAllThreads();
    }

    public LiveData<DataResponse<GetThreadByIdDTO>> getThreadById(int id) {
        return threadRepository.getThreadById(id);
    }

    public LiveData<DataResponse<CreateThreadDTO>> createThread(CreateThreadDTO createThreadDto) {
        return threadRepository.createThread(createThreadDto);
    }

    public LiveData<DataResponse<UpdateThreadDTO>> updateThread(UpdateThreadDTO updateThreadDto) {
        return threadRepository.updateThread(updateThreadDto);
    }

    public LiveData<DataResponse<Boolean>> deleteThread(int id) {
        return threadRepository.deleteThread(id);
    }

    // --- Replies ---

    public LiveData<DataResponse<GetReplyByIdDTO>> getReplyById(int id) {
        return threadRepository.getReplyById(id);
    }

    public LiveData<DataResponse<CreateReplyDTO>> createReply(CreateReplyDTO createReplyDto) {
        return threadRepository.createReply(createReplyDto);
    }

    public LiveData<DataResponse<UpdateReplyDTO>> updateReply(UpdateReplyDTO updateReplyDto) {
        return threadRepository.updateReply(updateReplyDto);
    }

    public LiveData<DataResponse<Boolean>> deleteReply(int id) {
        return threadRepository.deleteReply(id);
    }

    // --- Votes ---

    public LiveData<DataResponse<GetThreadVoteDTO>> getThreadVote(int threadId, String userId) {
        return threadRepository.getThreadVote(threadId, userId);
    }

    public LiveData<DataResponse<AddThreadVoteDTO>> addThreadVote(AddThreadVoteDTO addThreadVoteDto) {
        return threadRepository.addThreadVote(addThreadVoteDto);
    }

    public LiveData<DataResponse<UpdateThreadVoteDTO>> updateThreadVote(UpdateThreadVoteDTO updateThreadVoteDto) {
        return threadRepository.updateThreadVote(updateThreadVoteDto);
    }

    public LiveData<DataResponse<AddReplyVoteDTO>> addReplyVote(AddReplyVoteDTO addReplyVoteDto) {
        return threadRepository.addReplyVote(addReplyVoteDto);
    }
}
