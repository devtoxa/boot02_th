const deleteButton = document.getElementById('delete-btn')
if (deleteButton) {
    deleteButton.addEventListener('click', function (event) {
        let id = document.getElementById("article-id").value;
        fetch(`/api/article/${id}`, {method: 'delete'})
            .then(() => {
                alert("삭제 완료")
                location.replace('/articles');
            })
    });
}

const createButton = document.getElementById('create-btn')
if (createButton) {
    createButton.addEventListener('click', function (event) {
        fetch('/api/article',
            {
                method: 'POST',
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    title: document.getElementById('title').value,
                    content: document.getElementById('content').value
                })
            }
        ).then(() => {
            alert("등록완료");
            location.replace("/articles");
        })
    });
}

const modifyButton = document.getElementById("modify-btn");
if (modifyButton) {
    modifyButton.addEventListener('click', evt => {
        fetch(`/api/article`,
            {
                method: 'PUT',
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                        id : document.getElementById('article-id').value,
                        title: document.getElementById('title').value,
                        content: document.getElementById('content').value
                    }
                )
            }
        ).then(() => {
            alert("수정완료")
            location.replace("/articles");
        })
    })
}