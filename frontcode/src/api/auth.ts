import axios from 'axios'

export const login = (username: string, password: string) => {
    return axios.post('/api/novel/login', {
        username,
        password
    })
}

export const register = (username: string, password: string) => {
    return axios.post('/api/novel/register', {
        username,
        password
    })
}